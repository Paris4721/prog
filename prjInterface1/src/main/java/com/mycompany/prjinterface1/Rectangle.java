/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjinterface1;

/**
 *
 * @author lab_services_student
 */
public class Rectangle implements Shape{
    private double rWidth,rHeight;

    public Rectangle(double rWidth, double rHeight) {
        this.rWidth = rWidth;
        this.rHeight = rHeight;
    }
        
    @Override
    public double getArea(){
        return rWidth * rHeight;
    }
}
