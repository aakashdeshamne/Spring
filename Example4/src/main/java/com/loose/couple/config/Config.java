package com.loose.couple.config;

import com.loose.couple.UserDataProvider;
import com.loose.couple.UserDatabaseProvider;
import com.loose.couple.UserManager;
import com.loose.couple.WebDataProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
    @Bean
    UserDatabaseProvider userDatabaseProvider(){
        return new UserDatabaseProvider();
    }
    @Bean
    WebDataProvider webDataProvider(){
        return new WebDataProvider();
    }

//    @Bean(name = "userManagerFromDatabase")
//    UserManager userManager(UserDatabaseProvider userDatabaseProvider){
//        return new UserManager(userDatabaseProvider);
//    }
//    @Bean(name = "userManagerFromWeb")
//    UserManager userManager1(WebDataProvider webDataProvider){
//        return new UserManager(webDataProvider);
//    }
    @Bean
    UserManager userManager(UserDataProvider userDataProvider){
        return new UserManager(userDataProvider);
    }

}
