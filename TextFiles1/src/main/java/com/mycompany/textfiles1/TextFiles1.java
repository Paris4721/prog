/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.textfiles1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class TextFiles1 {

    public static void main(String[] args) {
        try{
            String sChoice = JOptionPane.showInputDialog(null,"1 to record\n2 to view");
            if(sChoice.equals("1")){
                int iNum = Integer.parseInt(JOptionPane.showInputDialog(null, "How many transactions?"));
                File sf = new File("sales.txt");
                FileWriter fw = new FileWriter(sf.getAbsoluteFile(),true);
                BufferedWriter bw = new BufferedWriter(fw);
                
                if(!sf.exists()){
                    sf.createNewFile();
                }
                
                for(int i = 0;i<iNum;i++){
                    String sName = JOptionPane.showInputDialog(null,"Enter sales persons name: ");
                    double rSales = Double.parseDouble(JOptionPane.showInputDialog(null,"Enter sales amount: "));
                    
                    bw.write(sName);
                    bw.newLine();
                    bw.write("" +rSales);
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(null, "saved");
                bw.close();
            }else if(sChoice.equals("2")){
                BufferedReader br = null;
                int iCount = 0;
                String sLine = "";
                String sDisplay="";
                double rTotal= 0;
                br = new BufferedReader(new FileReader("sales.txt"));
                while((sLine = br.readLine())!= null){
                    sDisplay += sLine + " - R";
                    sLine = br.readLine();
                    sDisplay += sLine + "\n";
                    rTotal += Double.parseDouble(sLine);
                    iCount++;
                }
                JOptionPane.showMessageDialog(null,sDisplay + "\n\nTOTAL: R"+ rTotal+ "\nAVG: R"+ (rTotal/iCount) + "\nCOUNT: "+ iCount);
                
            }else{
                JOptionPane.showMessageDialog(null,"please only enter 1 or 2");
        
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
