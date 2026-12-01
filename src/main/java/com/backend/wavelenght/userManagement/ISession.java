package com.backend.wavelenght.userManagement;

public interface ISession {
    ISession authenticate(IAuthentication auth);
    ISession open();
    ISession close();
    ISession associate(IUser user);
}
