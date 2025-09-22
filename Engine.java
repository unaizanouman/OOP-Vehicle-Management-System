/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.midmain;

/**
 *
 * @author PMYLS
 */
public class Engine {
    private String company;
    private int hp;
    private int cc;
    public Engine()
{
    this.company="\tABC";
    this.hp=47;
    this.cc=1800;

}
public void Engine(String comapny,int hp,int cc)
{
    this.company=company;
    this.hp=hp;
    this.cc=cc;
}
public void updateEngine(String company,int hp,int cc)
{
    this.company=company;
    this.hp=hp;
    this.cc=cc;
}
public void dispalyEngineInfo()
{
    System.out.println("_______________________________________________________");
    System.out.println("\tCompany name= "+this.company);
    System.out.println("\tHp= "+this.hp);
    System.out.println("\tCC= "+this.cc);
}
}
