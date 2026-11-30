package com.backend.wavelenght.userManagement;

import java.util.Map;

public class AuthenticationDatabase implements IAuthentication {
    private IDataBaseConnection database; //Idk what to do with this one
    private Map<String, String> permissionMap;
    
    @Override
    public void authenticateUser(IUser user) {
    }

    @Override
    public boolean isAuthenticated(IUser user) {
        return false;
    }

    @Override
    public Map<String, String> getPermissions(IUser user) {
        return null;
    }
}
