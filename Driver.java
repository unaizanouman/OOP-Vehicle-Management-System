/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.midmain;

/**
 *
 * @author PMYLS
 */
public class Driver {
    private String name;
    private String cnic;
    public Car c1;
    public Car c2;
    public Driver()
    {
        this.name="\tUnaiza Nouman";
        this.cnic="\tAB70855";
    }
    public Driver(String name,String cnic)
    {
        this.name=name;
        this.cnic=cnic;
    } 
    public void assignCar(Car c)
    {
        if(this.c1==null) 
        {
            this.c1=c;
            
        }
        else if (this.c2==null)
        {
            this.c2=c;
        }
        else
        {
            this.c1=c;
        }
    }
    public void displayDriver()
    {
        System.out.println("_______________________________________________________");
        System.out.println("\n\tDriver name= "+this.name);
        System.out.println("\tDriver cnic= "+this.cnic);
        if(this.c1!=null)
        {
            c1.displayCarInfo();
        }
        if(this.c2!=null)
        {
            c2.displayCarInfo();
        }
        if(this.c1==null && this.c2==null)
         {
          System.out.println("\t*---NO CAR ASSIGNED---*");  
         }
    }
}
