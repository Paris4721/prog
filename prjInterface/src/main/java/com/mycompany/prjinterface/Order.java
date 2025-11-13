/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.prjinterface;

/**
 *
 * @author lab_services_student
 */
public interface Order {
    public void setAmount(int iAmount);
    public void setPrice(double rPrice);
    
    public double getTotal();
}
