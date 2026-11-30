package com.backend.wavelenght.userManagement;

public interface ISession {
    void authenticate(IAuthentication auth);
    void open();
    void close();
    void associate(IUser user);
}
