package com.backend.wavelenght;

import com.backend.wavelenght.models.*;
import com.backend.wavelenght.storage.*;
import com.backend.wavelenght.viewers.*;
import java.io.UncheckedIOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

public class Scrum20SmokeTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) throws Exception {
        UUID owner = UUID.randomUUID();
        AxisRange range = new AxisRange(1, 2, 1);
        Signals signals = new Signals(owner, new Point[] {
                new Point(0, 10, Unit.VOLT), new Point(1, 20, Unit.VOLT),
                new Point(2, 30, Unit.MILLIVOLT), new Point(3, 40, Unit.VOLT)
        });
        check(signals.getPoints(range).length == 2, "Range includes both endpoints");
        Point[] copy = signals.getPoints();
        copy[0] = null;
        check(signals.getPoints()[0] != null, "Point array is protected");
        View view = new View(owner, range, new AxisRange(0, 50, 1));
        Annotation annotation = new Annotation(owner, "First", "Note");
        AnnotationInterfaceItem item = new AnnotationInterfaceItem(annotation);
        SignalsInterfaceItem signalItem = new SignalsInterfaceItem(signals);
        ViewInterfaceItem viewItem = new ViewInterfaceItem(view);
        item.setAnchor(signalItem);
        item.setSizeX(50);
        item.setSizeY(20);
        item.setPositionX(5);
        item.setPositionY(10);
        item.setZIndex(2);
        item.hide();
        check(!item.isVisible(), "Hide");
        item.show();
        check(item.isVisible() && item.getAnchor() == signalItem && item.getZIndex() == 2
                && item.getSizeX() == 50 && item.getSizeY() == 20
                && item.getPositionX() == 5 && item.getPositionY() == 10
                && item.getAnnotation() == annotation && signalItem.getSignals() == signals
                && viewItem.getView() == view, "Viewer state");

        Path folder = Files.createTempDirectory("scrum20-");
        try {
            PersistentStorageLocal storage = new PersistentStorageLocal(folder.toString());
            storage.write(annotation);
            annotation.setContent("Second");
            storage.update(annotation);
            check(Arrays.equals(storage.getSnapshotList(annotation), new int[] {1, 2}), "Version list");
            PersistentStorageLocal reopened = new PersistentStorageLocal(folder.toString());
            Annotation loaded = new Annotation(annotation.getId(), owner, "", "");
            reopened.read(loaded);
            check(loaded.getContent().equals("Second"), "Read after reopening");
            reopened.getSnapshot(loaded, 1);
            check(loaded.getContent().equals("First"), "Read snapshot");
            reopened.update(loaded);
            reopened.removeSnapshot(loaded, 3);
            reopened.snapshot(loaded);
            check(Arrays.equals(reopened.getSnapshotList(loaded), new int[] {1, 2, 4}), "Snapshot IDs are not reused");
            reopened.delete(loaded);
            try {
                reopened.read(loaded);
                throw new AssertionError("Deleted item must not be readable");
            } catch (UncheckedIOException expected) { }
            reopened.restore(loaded);
            check(loaded.getContent().equals("First"), "Restore deleted item");
            storage.write(signals);
            Signals loadedSignals = new Signals(signals.getId(), owner, new Point[0]);
            reopened.read(loadedSignals);
            check(loadedSignals.getPoints().length == 4 && loadedSignals.getPoints()[2].getUnit() == Unit.MILLIVOLT,
                    "Signals and units survive storage");
            storage.write(view);
            View loadedView = new View(view.getId(), owner, new AxisRange(0, 0, 1), new AxisRange(0, 0, 1));
            reopened.read(loadedView);
            check(loadedView.getRangeX().getRangeStart() == 1 && loadedView.getRangeY().getRangeEnd() == 50,
                    "View ranges survive storage");
        } finally {
            try (Stream<Path> paths = Files.walk(folder)) {
                for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) Files.delete(path);
            }
        }
        System.out.println("SCRUM-20 smoke tests passed");
    }
}
