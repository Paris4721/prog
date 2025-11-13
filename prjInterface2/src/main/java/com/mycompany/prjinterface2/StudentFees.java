/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjinterface2;

/**
 *
 * @author lab_services_student
 */
public class StudentFees implements Student, StudentDetails{
    private double rTotal;
    private String sName, sCourse;

    public StudentFees(double rTotal, String sName, String sCourse) {
        this.rTotal = rTotal;
        this.sName = sName;
        this.sCourse = sCourse;
    }
    
    @Override
    public double PartTime(){
        return rTotal*6;
    }
    @Override
    public double FullTime(){
        return rTotal*12;
    }
    @Override
    public String getName(){
        return sName;
    }
    @Override
    public String getCourse(){
        return sCourse;
    }
}
