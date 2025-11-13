/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjrandomaccesstextfiles;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class PrjRandomAccessTextFiles {

    private static Scanner scan = new Scanner(System.in);
    private static int iProductID = 0;
    private static String sName = "", sChoice = "";
    private static double rPrice = 0.0;
    private static String sFileName = "";
    private static RandomAccessFile raf;
    
    public static void main(String[] args) {
        try{
            boolean bCarryOn = true;
            while(bCarryOn){
                System.out.println("WELCOME TO THE PRODUCT CAPTURE SYSTEM");
                System.out.println("-------------------------------------");
                System.out.println("Enter (1) to save, (2) to read:  ");
                sChoice = scan.next();
                
                if(sChoice.equals("1")){
                    write(sFileName);
                }else{
                    System.out.println("enter product ID: ");
                    sFileName = scan.next()+ ".dat";
                    readFile(sFileName);
                }
                System.out.println("would you like to continue (y) or (n)");
                sChoice = scan.next();
                if(sChoice.toLowerCase().equals("n")){
                    bCarryOn = false;
                }
            }
        }
        catch(Exception ex){
            System.out.println("error: " + ex.toString());
        }
    }

    private static void write(String sFileName) throws IOException {
        System.out.println("ID: ");
        iProductID = scan.nextInt();
        System.out.println("name: ");
        sName = scan.next();
        System.out.println("price: ");
        rPrice = scan.nextDouble();
        
        raf = new RandomAccessFile(iProductID + ".dat","rw");
        raf.write(iProductID);
        raf.writeUTF(sName);
        raf.writeUTF(""+rPrice);
        raf.close();
    }

    private static void readFile(String sFileName) throws IOException{
        raf = new RandomAccessFile(sFileName,"rw");
        iProductID = raf.readInt();
        sName = raf.readUTF();
        String sPrice = raf.readUTF();
        
        System.out.println("PRODUCT ID: " + iProductID);
        System.out.println("PRODUCT NAME: " + sName);
        System.out.println("PRODUCT PRICE: " + sPrice);
        raf.close();
    }
}
