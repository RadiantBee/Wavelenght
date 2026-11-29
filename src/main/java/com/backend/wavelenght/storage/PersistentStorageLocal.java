package com.backend.wavelenght.storage;

import java.io.*;
import java.nio.file.*;
import java.util.Objects;
import java.util.stream.Stream;

public class PersistentStorageLocal implements IPersistentStorage {
    private final Path location;
    // Only the domain classes needed for local storage are accepted.
    private static final ObjectInputFilter FILTER = ObjectInputFilter.Config.createFilter(
            "maxdepth=16;maxarray=10000000;maxrefs=30000000;maxbytes=536870912;"
            + "com.backend.wavelenght.models.Annotation;com.backend.wavelenght.models.View;"
            + "com.backend.wavelenght.models.Signals;com.backend.wavelenght.models.StorageItem;"
            + "com.backend.wavelenght.models.Point;com.backend.wavelenght.models.AxisRange;"
            + "com.backend.wavelenght.models.Unit;java.util.UUID;java.lang.Enum;java.lang.String;!*");

    public PersistentStorageLocal(String location) {
        this.location = Path.of(location).toAbsolutePath().normalize();
    }

    private Path folder(IStorageItem item) {
        return location.resolve(Objects.requireNonNull(item.getId()).toString());
    }
    private Path current(IStorageItem item) { return folder(item).resolve("current.bin"); }
    private Path deleted(IStorageItem item) { return folder(item).resolve("deleted.bin"); }
    private Path versions(IStorageItem item) { return folder(item).resolve("versions"); }
    private Path version(IStorageItem item, int id) {
        if (id < 1) throw new IllegalArgumentException("Invalid snapshot ID");
        return versions(item).resolve(id + ".bin");
    }

    private void save(IStorageItem item, Path path) {
        try {
            Files.createDirectories(path.getParent());
            Path temporary = Files.createTempFile(path.getParent(), "item-", ".tmp");
            try {
                try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temporary))) {
                    out.writeObject(item);
                }
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            } finally {
                Files.deleteIfExists(temporary);
            }
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }

    private void load(IStorageItem item, Path path) {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            in.setObjectInputFilter(FILTER);
            item.restoreFrom((IStorageItem) in.readObject());
        } catch (IOException e) { throw new UncheckedIOException(e); }
        catch (ClassNotFoundException e) { throw new IllegalStateException(e); }
    }

    public synchronized void read(IStorageItem item) { load(item, current(item)); }

    public synchronized void write(IStorageItem item) {
        if (Files.exists(deleted(item))) throw new IllegalStateException("Item is deleted");
        item.update();
        save(item, current(item));
        snapshot(item);
    }

    public synchronized void update(IStorageItem item) {
        requireCurrent(item);
        write(item);
    }

    public synchronized void delete(IStorageItem item) {
        move(current(item), deleted(item));
    }

    // Soft deletion: restore the last saved item, keeping its snapshots.
    public synchronized void restore(IStorageItem item) {
        move(deleted(item), current(item));
        read(item);
    }

    private void move(Path source, Path target) {
        try { Files.move(source, target); }
        catch (IOException e) { throw new UncheckedIOException(e); }
    }

    private void requireCurrent(IStorageItem item) {
        if (!Files.isRegularFile(current(item))) throw new IllegalStateException("Item is not saved");
    }

    public synchronized void snapshot(IStorageItem item) {
        requireCurrent(item);
        Path counter = folder(item).resolve("last-snapshot.txt");
        try {
            int last = Files.exists(counter) ? Integer.parseInt(Files.readString(counter).trim()) : 0;
            int next = Math.addExact(last, 1);
            Files.writeString(counter, Integer.toString(next));
            save(item, version(item, next));
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }

    public synchronized void getSnapshot(IStorageItem item, int id) { load(item, version(item, id)); }

    public synchronized void removeSnapshot(IStorageItem item, int id) {
        try { Files.delete(version(item, id)); }
        catch (IOException e) { throw new UncheckedIOException(e); }
    }

    public synchronized int[] getSnapshotList(IStorageItem item) {
        Path path = versions(item);
        if (!Files.exists(path)) return new int[0];
        try (Stream<Path> files = Files.list(path)) {
            return files.filter(Files::isRegularFile).map(p -> p.getFileName().toString())
                    .filter(name -> name.matches("[1-9][0-9]*\\.bin"))
                    .mapToInt(name -> Integer.parseInt(name.substring(0, name.length() - 4)))
                    .sorted().toArray();
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }
}
