package com.backend.wavelenght.storage;

import java.io.Serializable;
import java.util.UUID;

public interface IStorageItem extends Serializable {
    void update();
    UUID getId();
    // Needed to load saved state into the supplied object.
    void restoreFrom(IStorageItem item);
}
