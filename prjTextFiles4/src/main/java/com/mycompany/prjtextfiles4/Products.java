/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjtextfiles4;

import java.io.BufferedReader;
import java.io.FileReader;

/**
 *
 * @author lab_services_student
 */
public class Products implements IProducts{
    
    private static String[] sProductID = new String[3];
    private static String[] sProduct = new String[3];
    private static double[] rCost = new double[3];
    
    @Override
    public void loadProducts(){
       try{
           int iIndex = 0;
           BufferedReader br = new BufferedReader(new FileReader("Products.txt"));
           String sLine;
           
           while((sLine = br.readLine()) != null){
               sProductID[iIndex] = sLine;
               sLine = br.readLine();
               sProduct[iIndex] = sLine;
               sLine = br.readLine();
               rCost[iIndex] = Double.parseDouble(sLine);
               iIndex+=1;
           }
       }
       catch(Exception ex){
           throw new RuntimeException("error: " + ex.toString());
       }
    }
    @Override
    public String searchProducts(String sSearch){
        String sDisplay = "";
        boolean bFound = false;
        
        for( int i = 0;i<3;i++){
            if (sSearch.equals(sProductID[i])){
            sDisplay+= "Product ID: " + sProductID[i];
            sDisplay+= "\nProduct: " + sProduct[i];
            sDisplay+= "\nPrice: R" + rCost[i];
            bFound = true;
            }
        }
        if (bFound){
        return sDisplay;
        }else{
            return "product not found";
        }
    }
}
