package com.example.config;

import com.example.beans.Person;
import com.example.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {
    @Bean
    Vehicle vehicle(){
        var veh=new Vehicle();
        veh.setName("Audi");
        return veh;
    }
    @Bean
    Person person(){
        var person=new Person("John");
        person.setVehicle(vehicle());
        return person;
    }

    @Bean
    Person person2(Vehicle vehicle){
        var person=new Person("John");
        person.setVehicle(vehicle);
        return person;
    }

}
