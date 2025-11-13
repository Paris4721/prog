/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjtrycatch1;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjTryCatch1 {

    public static void main(String[] args) {
        String[][] sStudents = {
            {"1","John Doe I"},
            {"2","John Doe II"},
            {"3","John Doe III"},
            {"4","John Doe the Short"},
            {"5","John Doe V"},
            {"6","John Doe VI"},
            {"7","Jane Doe the Transvestite"},
            {"8","John Doe VIII"},
            {"9","John Doe IX"},
            {"10","John Doe X"}
        };
        
        int iIndex = 0;
        
        try
        {
            String sPos = JOptionPane.showInputDialog(null,"Please enter position of the student: ");
            iIndex = Integer.parseInt(sPos) - 1;
            JOptionPane.showMessageDialog(null, "Pos: "+ sStudents[iIndex][0]+ "\nName: "+sStudents[iIndex][1]);
        }
        catch(ArrayIndexOutOfBoundsException ex)
        {
            JOptionPane.showMessageDialog(null, "out of bounds error");
            JOptionPane.showMessageDialog(null, "between 1 and 10");
        }
        catch(NumberFormatException ex)
        {
            JOptionPane.showMessageDialog(null, "parse error");
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(null, "error: " +ex.toString() );
        }
       
    }
}
