package com.ioc.loose.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class IoCLooseCouplingExample {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationIoCLooseCouplingExample.xml");

        UserManager userManagerWithDB = (UserManager) context.getBean("userManager1");
        System.out.println(userManagerWithDB.getUserInfo());

        UserManager userManagerWithWebService = (UserManager) context.getBean("userManager2");
        System.out.println(userManagerWithWebService.getUserInfo());

        UserManager userManagerWithDB2 = (UserManager) context.getBean("userManager3");
        System.out.println(userManagerWithDB2.getUserInfo());
    }
}
