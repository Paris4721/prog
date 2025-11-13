/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjguis9;

/**
 *
 * @author lab_services_student
 */
public class mealOrder implements iMealOrder{
    private static final double VAT = 0.15;
    private String sMeal;
    private int iNum;
    private double rPrice;

    public mealOrder(String sMeal, int iNum, double rPrice) {
        this.sMeal = sMeal;
        this.iNum = iNum;
        this.rPrice = rPrice;
    }

    @Override
    public double calcTotal(int iNum, double rPrice){
        double  rSub = iNum * rPrice;
        double rVAT = rSub * 0.15;
        return rSub +rVAT;
    }
    @Override
    public boolean validateData(String sMeal, int iNum, double rPrice){
        if(sMeal==null|| sMeal.isEmpty()){
            return false;
        }
        if(rPrice <=0 ){
            return false;
        }
        if(iNum <=0 ){
            return false;
        }
        return true;
    }
    
    public double calcVat(){
        return(iNum*rPrice)*VAT;
    }
    public double getPrice(){
        return rPrice;
    }
    public int getNum(){
        return iNum;
    }
    public String getMeal(){
        return sMeal;
    }

    
}
