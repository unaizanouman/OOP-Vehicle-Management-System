/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.midmain;

/**
 *
 * @author PMYLS
 */
public class MidMain {

    public static void main(String[] args) {
        Car car1=new Car();
        Car car2=new Car(2014,"Blue");
        Car car3=new Car(2020,"Green");
        Driver d=new Driver();
        d.displayDriver();
        System.out.println("\n");
        d.assignCar(car1);
        d.displayDriver();
        System.out.println("\n");
        d.assignCar(car2);
        d.displayDriver();
    }
}
