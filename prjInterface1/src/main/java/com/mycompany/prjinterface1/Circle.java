/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjinterface1;
import java.util.Scanner;
/**
 *
 * @author lab_services_student
 */
public class Circle implements Shape{
    private double rRadius;

    public Circle(double rRadius) {
        this.rRadius = rRadius;
    }
    
    public double getArea(){
        return  Math.PI *(rRadius * rRadius);
    }
}
