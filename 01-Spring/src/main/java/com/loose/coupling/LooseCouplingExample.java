package com.loose.coupling;

public class LooseCouplingExample {
    public static void main(String[] args) {
        UserDataProvider databaseProvider1 = new UserDatabaseProvider1();
        // passing the implementation of the interface which is a class
        UserManager userManagerWithDB = new UserManager(databaseProvider1);
        System.out.println(userManagerWithDB.getUserInfo());

        UserDataProvider webserviceProvider2 = new WebServiceDataProvider2();
        // passing the implementation of the interface which is a class
        UserManager userManagerWithWebService = new UserManager(webserviceProvider2);
        System.out.println(userManagerWithWebService.getUserInfo());

        UserDataProvider databaseProvider3 = new UserDatabaseProvider3();
        // passing the implementation of the interface which is a class
        UserManager userManagerWithDB2 = new UserManager(databaseProvider3);
        System.out.println(userManagerWithDB2.getUserInfo());
    }
}
