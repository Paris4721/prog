/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjinterface2;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjInterface2 {

    public static void main(String[] args) {
        String sName = JOptionPane.showInputDialog("Name: ");
        String sCourse = JOptionPane.showInputDialog("Name: ");
        double rTotal = Double.parseDouble(JOptionPane.showInputDialog("Fees: "));
        int iStatus = Integer.parseInt(JOptionPane.showInputDialog("1)full\n2)part\n\n"));
        
        StudentFees f = new StudentFees(rTotal, sName, sCourse);
        if(iStatus ==1){
            JOptionPane.showMessageDialog(null,"Name: "+ f.getName() + "\nCourse: "+ f.getCourse() + "\n fees: R" + f.FullTime());
        }else if(iStatus ==2){
            JOptionPane.showMessageDialog(null,"Name: "+ f.getName() + "\nCourse: "+ f.getCourse() + "\n fees: R" + f.PartTime());
        }else{
            JOptionPane.showMessageDialog(null,"Invalid");
        }
    }
}
