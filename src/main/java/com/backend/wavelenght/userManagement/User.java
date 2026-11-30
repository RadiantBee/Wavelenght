package com.backend.wavelenght.userManagement;

import java.util.UUID;

public class User implements IUser {
    private UUID id;

    @Override
    public UUID getId() {
        return id;
    }
}
