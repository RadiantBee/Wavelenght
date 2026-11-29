package com.backend.wavelenght.storage;

public interface IPersistentStorage {
    void read(IStorageItem item);
    void write(IStorageItem item);
    void delete(IStorageItem item);
    void update(IStorageItem item);
    void snapshot(IStorageItem item);
    void getSnapshot(IStorageItem item, int id);
    void removeSnapshot(IStorageItem item, int id);
    int[] getSnapshotList(IStorageItem item);
}
