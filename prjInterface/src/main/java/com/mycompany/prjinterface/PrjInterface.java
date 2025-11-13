/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjinterface;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjInterface {

    public static void main(String[] args) {
        double rPrice = Double.parseDouble(JOptionPane.showInputDialog(null, "Price: "));
        int iAmount = Integer.parseInt(JOptionPane.showInputDialog(null, "Amount: "));
        ProcessOrder po = new ProcessOrder();
        po.setAmount(iAmount);
        po.setPrice(rPrice);
        JOptionPane.showMessageDialog(null,"total: "+ rPrice);
    }
}
