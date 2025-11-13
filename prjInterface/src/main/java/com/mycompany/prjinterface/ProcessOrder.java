/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjinterface;

/**
 *
 * @author lab_services_student
 */
public class ProcessOrder implements Order {
    
    private int iAmount;
    private double rPrice;
    
    @Override
    public void setAmount(int iAmount){
       this.iAmount = iAmount; 
    }
    @Override
    public void setPrice(double rPrice){
        this.rPrice = rPrice;
    }
    @Override
    public double getTotal(){
        return iAmount*rPrice;
    }
    
}
