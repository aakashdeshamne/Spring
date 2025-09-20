package com.example.config;

import com.example.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ProjectConfig {
    @Bean(name="veh1")
    Vehicle vehicle1(){
        var veh=new Vehicle();
        veh.setName("Audi");
        return veh;
    }
    @Primary
    @Bean(value = "veh2")
    Vehicle vehicle2(){
        var veh=new Vehicle();
        veh.setName("BMW");
        return veh;
    }
    @Bean("veh3")
    Vehicle vehicle3(){
        var veh=new Vehicle();
        veh.setName("Mercedes");
        return veh;
    }
}
