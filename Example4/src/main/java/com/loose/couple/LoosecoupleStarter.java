package com.loose.couple;

public class LoosecoupleStarter {
    public static void main(String[] args) {
        UserManager userManager=new UserManager(new UserDatabaseProvider());
        System.out.println(userManager.getUserData());
        UserManager userManager1=new UserManager(new WebDataProvider());
        System.out.println(userManager1.getUserData());
    }
}
