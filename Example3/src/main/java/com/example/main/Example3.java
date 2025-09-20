package com.example.main;

import com.example.beans.Person;
import com.example.beans.Vehicle;
import com.example.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example3 {
    public static void main(String[] args) {

        var contex=new AnnotationConfigApplicationContext(ProjectConfig.class);
        var vehicle=contex.getBean(Vehicle.class);
        var person=contex.getBean(Person.class);
        System.out.println("The name of the person is "+person.getName());
        System.out.println("The name of the vehicle is "+vehicle.getName());
        System.out.println("The name of the Car That Person Own is "+person.getVehicle());
        contex.close();
    }
}
