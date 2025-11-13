/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjmodelice;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class PrjModelIce {
        private static String sUser,sPass, sConfirm;
        private static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("(1) to register any other key to login: ");
        String sChoice = scan.nextLine();
        System.out.print("Enter name: ");
        String sName = scan.nextLine();
        System.out.print("Enter password: ");
        String sPass = scan.nextLine();
    }
}
