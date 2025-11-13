/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjtextfiles;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjTextFiles {

    public static void main(String[] args) {
        try{
            String sName = JOptionPane.showInputDialog(null,"Enter name: ");
            String sTel = JOptionPane.showInputDialog(null,"Enter number: ");
            int iConfirm = JOptionPane.showConfirmDialog(null, "Save?","Confirm",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if(iConfirm == JOptionPane.YES_OPTION){
                File sf = new File("Contacts.txt");
                if(!sf.exists()){
                    sf.createNewFile();
                }
                FileWriter fw = new FileWriter(sf.getAbsoluteFile(),true);
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write(sName);
                bw.newLine();
                bw.write(sTel);
                bw.newLine();
                bw.newLine();
                bw.close();
                
                JOptionPane.showMessageDialog(null,"contact has been saved");
            }else{
                JOptionPane.showMessageDialog(null,"contact not saved");
            }
            
        }
        catch(IOException e){
            JOptionPane.showMessageDialog(null,"error saving file");
        }
        catch(Exception ex){
            JOptionPane.showMessageDialog(null,"error " + ex.toString());
        }
    }
}
