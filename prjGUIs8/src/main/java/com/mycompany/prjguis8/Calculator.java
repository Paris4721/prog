/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjguis8;

/**
 *
 * @author lab_services_student
 */
public class Calculator {
    double rNum1, rNum2;
    int index;
    public Calculator(double rNum1, double rNum2, int index) {
        this.rNum1 = rNum1;
        this.rNum2 = rNum2;
        this.index = index;
    }
    public double performCalculation(){
        if(index == 0){
            return plus();
        } else if(index == 1){
            return minus();
        } else if(index == 2){
            return multiply();
        } else if(index == 3){
            return divide();
        }else{
            return -0;
        }
        
    }
    public double plus(){
        return rNum1 + rNum2;
    }
    public double minus(){
        return rNum1 - rNum2;
    }
    public double multiply(){
        return rNum1 * rNum2;
    }
    public double divide(){
        return rNum1 / rNum2;
    }
}
