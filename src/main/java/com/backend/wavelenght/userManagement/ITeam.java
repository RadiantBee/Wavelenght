package com.backend.wavelenght.userManagement;

public interface ITeam {
    User[] getUsers();
    User getOwner();
    void setOwner(User user);
}
