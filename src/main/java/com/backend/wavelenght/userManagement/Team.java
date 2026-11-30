package com.backend.wavelenght.userManagement;

public class Team implements ITeam {
    private IUser[] users;
    private IUser owner;

    @Override
    public User[] getUsers() {
        return (User[]) users;
    }

    @Override
    public User getOwner() {
        return (User) owner;
    }

    @Override
    public void setOwner(User user) {
        this.owner = user;
    }
}
