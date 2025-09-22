/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.midmain;

/**
 *
 * @author PMYLS
 */
public class Car extends Vehicle {
    private int carModel;
    private String color;
    Engine e1;
    public Car()
    {
        this.e1=new Engine();
        this.carModel=2020;
        this.color="Black";
    }
    
    Car(int carModel,String color)
    {
        this.e1=new Engine();
        e1.Engine("ABC",24,1600);
        this.carModel=2017;
        this.color="White";
    }
    public void displayCarInfo()
    {
        System.out.println("_______________________________________________________");
        System.out.println("\n\tCar Model: "+this.carModel);
        System.out.println("\tcolor: "+this.color);
        e1.dispalyEngineInfo();
    }
}
