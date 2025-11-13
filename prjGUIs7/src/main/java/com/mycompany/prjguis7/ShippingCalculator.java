/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjguis7;

/**
 *
 * @author lab_services_student
 */
public class ShippingCalculator {
    private double rWeight;
    private String sType;

    public ShippingCalculator(double rWeight, String sType) {
        this.rWeight = rWeight;
        this.sType = sType;
    }
    
    public double calc(){
        double rCost = 0;
        if(sType.equals("Standard")){
            rCost = rWeight *5;
        }else if(sType.equals("Express")){
            rCost = rWeight *10;
        }else if(sType.equals("Overnight")){
            rCost = rWeight *15;
        }
        return rCost;
    }
    
    public String getSummary(){
        return "Weight: \t"+rWeight+"kg\nType: \t" + sType + "\nCost: \tR" +calc();
    }
}
