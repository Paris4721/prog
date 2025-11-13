/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjtextfiles3;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 *
 * @author lab_services_student
 */
public class PrjTextFiles3 {

    public static void main(String[] args) throws IOException {
        Path file = Paths.get("Employees.txt");
        
        String[] arrEmp = new String[3];
        String sRead = "";
        String sDelim = ",";
        int iID;
        String sName;
        double rRate,rGross;
        final double hrs = 40;
        double rTotal=0;
        try{
        InputStream input = new BufferedInputStream(Files.newInputStream(file));
        
        try(BufferedReader br = new BufferedReader(new InputStreamReader(input))){
            sRead = br.readLine();
            while (sRead!=null){
                arrEmp = sRead.split(sDelim);
                
                iID = Integer.parseInt(arrEmp[0]);
                sName = arrEmp[1];
                rRate = Double.parseDouble(arrEmp[2]);
                
                rGross = rRate*hrs;
                   
                System.out.println("ID: "+ iID+", Name: "+ sName+", Rate: R"+ rRate+", Gross: R"+ rGross);
                
                rTotal+= rGross;
                sRead = br.readLine();
            }
        }
        catch(Exception ex){
            System.out.println("Error Message: "+ ex.toString());
        }
            System.out.println("Total gross payroll is R" + rTotal);
    }
        catch(Exception ex){
            System.out.println("Error Message: "+ ex.toString());
        }
}
}
