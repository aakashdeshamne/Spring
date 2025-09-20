package com.loose.couple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserManager {
    public UserDataProvider userDataProvider;
    @Autowired
    public UserManager(UserDataProvider userDataProvider) {
        this.userDataProvider = userDataProvider;
    }
    public String getUserData() {
        return userDataProvider.getUserData();
    }
}
