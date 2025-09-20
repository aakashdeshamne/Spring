package com.loose.couple.config;


import com.loose.couple.UserManager;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Starter {
    public static void main(String[] args) {
        var context=new AnnotationConfigApplicationContext(Config.class);

        UserManager userManagerfromdatabase=context.getBean("userManagerFromDatabase",UserManager.class);
        System.out.println(userManagerfromdatabase.getUserData());

        UserManager userManagerfromweb=context.getBean("userManagerFromWeb",UserManager.class);
        System.out.println(userManagerfromweb.getUserData());

    }
}
