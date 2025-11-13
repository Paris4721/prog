/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjtrycatch;

/**
 *
 * @author lab_services_student
 */
public class PrjTryCatch {

    public static void main(String[] args) {
        try
        {
            int iNum1 = 5;
            int iNum2 = 2;
            
            System.out.println("Answer: "+ (iNum1 /iNum2));
        }
        catch(ArithmeticException ex)
        {
            System.out.println("you should not divide by zero");   
        }
        catch(Exception ex)
        {
            System.out.println("ERROR");   
        }
    }
}
