package com.ioc.loose.coupling;

public class UserDatabaseProvider3 implements UserDataProvider {
    @Override
    public String getUserDetails(){
        return "datasource 3: user details from database 2";
    }
}
