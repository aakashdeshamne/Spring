package com.example.main;

import com.example.beans.Vehicle;
import com.example.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example1 {
    public static void main(String[] args) {
        Vehicle vehicle=new Vehicle();
        vehicle.setName("Honda");
        System.out.println("The name of the vehicle is "+vehicle.getName());

        var contex=new AnnotationConfigApplicationContext(ProjectConfig.class);
        Vehicle vehicle1=contex.getBean(Vehicle.class);
        System.out.println("Name of the Vehicle is "+vehicle1.getName());
        contex.close();

    }
}
