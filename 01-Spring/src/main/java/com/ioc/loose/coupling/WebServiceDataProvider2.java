package com.ioc.loose.coupling;

public class WebServiceDataProvider2 implements UserDataProvider {
    @Override
    public String getUserDetails(){
        return "datasource 2: fetching data from web service!";
    }
}
