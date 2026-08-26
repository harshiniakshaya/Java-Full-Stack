package com.ioc.loose.coupling;

public class UserDatabaseProvider1 implements UserDataProvider {
    @Override
    public String getUserDetails(){
        return "datasource 1: user details from database 1";
    }
}
