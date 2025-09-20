package com.example.main;

import com.example.beans.Vehicle;
import com.example.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example2 {
    public static void main(String[] args) {
        var contex=new AnnotationConfigApplicationContext(ProjectConfig.class);
        var veh1=contex.getBean("veh1",Vehicle.class);
        System.out.println(veh1.getName());

        var veh2=contex.getBean("veh2",Vehicle.class);
        System.out.println(veh2.getName());

        var veh3=contex.getBean("veh3",Vehicle.class);
        System.out.println(veh3.getName());

    }
}
