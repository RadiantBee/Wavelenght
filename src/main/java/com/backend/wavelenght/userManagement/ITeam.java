package com.backend.wavelenght.userManagement;

public interface ITeam {
    IUser[] getUsers();
    IUser getOwner();
    ITeam setOwner(IUser user);
}
