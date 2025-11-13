/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjexceptioncustom;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjExceptionCustom {

    public static void main(String[] args) {
        try{
            Student s = new Student("s",100,100,100);
            double rCass = s.Cass();
            double rCass2 = s.Cass2();
            JOptionPane.showMessageDialog(null,"Your mark is: " + rCass + "\nYou can write");
        }
        catch(DidNotMakeCass ex){
             JOptionPane.showMessageDialog(null,"Your mark is too low\nYou can't write"+ ex.toString());
        }
        catch(DidMakeCass ex){
             JOptionPane.showMessageDialog(null, "passed with distinction"+ex.toString());
        }
    }
}
