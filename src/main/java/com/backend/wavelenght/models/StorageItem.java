package com.backend.wavelenght.models;

import com.backend.wavelenght.storage.IStorageItem;
import java.util.Objects;
import java.util.UUID;

public abstract class StorageItem implements IStorageItem {
    private static final long serialVersionUID = 1L;
    private final UUID id;
    private UUID owner;
    private long modifiedAt;

    protected StorageItem(UUID id, UUID owner) {
        this.id = Objects.requireNonNull(id);
        this.owner = Objects.requireNonNull(owner);
        update();
    }

    public UUID getId() { return id; }
    public UUID getOwner() { return owner; }
    public void setOwner(UUID owner) { this.owner = Objects.requireNonNull(owner); }
    public long getModifiedAt() { return modifiedAt; }
    public final void update() { modifiedAt = System.currentTimeMillis(); }

    public final void restoreFrom(IStorageItem item) {
        if (item == null || item.getClass() != getClass() || !id.equals(item.getId())) {
            throw new IllegalArgumentException("Item type or ID does not match");
        }
        StorageItem source = (StorageItem) item;
        copyData(source);
        owner = source.owner;
        modifiedAt = source.modifiedAt;
    }

    protected abstract void copyData(StorageItem source);
}
