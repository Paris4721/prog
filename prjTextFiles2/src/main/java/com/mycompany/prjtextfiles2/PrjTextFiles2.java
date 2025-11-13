/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjtextfiles2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class PrjTextFiles2 {

public static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        try{
            
            System.out.println("1 to register");
            System.out.println("2 to login");
            System.out.print("choice: ");
            String sChoice = scan.nextLine();
            if(sChoice.equals("1")){
                
                register();
            }else if(sChoice.equals("2")){
                login();
        }else{
                System.out.println("please only enter 1 or 2");
            }
}
        catch(IOException e){
            System.out.println("error saving file");
        }
        catch(Exception ex){
            System.out.println("error " + ex.toString());
        }
    }


    private static void login() throws FileNotFoundException, IOException {
        try{
        BufferedReader br = null;
                int iCount = 0;
                System.out.print("Enter name: ");
                String sName = scan.nextLine();
                System.out.print("Enter password: ");
                String sPass = scan.nextLine();
                
                boolean bFlag = false;
                boolean bPass = false;
                String sLine="";
                br = new BufferedReader(new FileReader("login.txt"));
                while((sLine = br.readLine())!= null){
                    if (sLine.equals(sName)){
                        bFlag = true;
                        sLine = br.readLine();
                       
                        if(sLine.equals(sPass)){
                            System.out.println("user successfully logged in");                        
                        }else{
                            System.out.println("password incorrect");
                        }
                }
                }
                if ((bFlag != true)&&(bPass != true)){
                    System.out.println(sName + " not found");
                }
            }
        catch(IOException e){
            System.out.println("error saving file");
        }
        catch(Exception ex){
            System.out.println("error " + ex.toString());
        }
    }

    private static void register() {
        try{
        File sf = new File("login.txt");
                FileWriter fw = new FileWriter(sf.getAbsoluteFile(),true);
                BufferedWriter bw = new BufferedWriter(fw);
                
                if(!sf.exists()){
                    sf.createNewFile();
                }
                
                
                    System.out.print("Enter name: ");
                    String sName = scan.nextLine();
                    System.out.print("Enter password: ");
                    String sPass = scan.nextLine();
                    
                    
                    bw.write(sName);
                    bw.newLine();
                    bw.write(sPass);
                    bw.newLine();
                
                System.out.println("saved");
                bw.close();
        }catch(IOException e){
            System.out.println("error saving file");
        }
        catch(Exception ex){
            System.out.println("error " + ex.toString());
        }
    }
            
    }
