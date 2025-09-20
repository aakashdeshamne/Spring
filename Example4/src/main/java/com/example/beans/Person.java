package com.example.beans;

public class Person {
    private String name;
    public Vehicle vehicle;

    public Person(String name){
        this.name=name;
    }
    public void setName(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }

    public void setVehicle(Vehicle vehicle){
        this.vehicle=vehicle;
    }

    public String getVehicle(){
        return vehicle.getName();
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                '}';
    }

}
