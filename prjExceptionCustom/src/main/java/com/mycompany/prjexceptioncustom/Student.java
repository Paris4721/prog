/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjexceptioncustom;

/**
 *
 * @author lab_services_student
 */
public class Student {
    private String sName = "";
    private double rAss = 0;
    private double rTest = 0;
    private double rIce = 0;

    public Student(String sName,double rAss,double rTest,double rIce) {
        this.sName = sName;
        this.rAss = rAss;
        this.rTest = rTest;
        this.rIce = rIce;
    }
    
    public double Cass() throws DidNotMakeCass{
        double rCass = (rAss + rAss + rIce)/3;
        if (rCass < 50){
            throw(new DidNotMakeCass());
            
        }else 
        return rCass;
    }
    public double Cass2() throws DidMakeCass{
        double rCass = (rAss + rAss + rIce)/3;
        if (rCass > 75){
            throw(new DidMakeCass());
            
        }else 
        return rCass;
    }

    
    
    
}
