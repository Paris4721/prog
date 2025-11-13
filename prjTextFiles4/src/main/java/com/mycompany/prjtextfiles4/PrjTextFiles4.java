/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjtextfiles4;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjTextFiles4 {

    public static void main(String[] args) {
        Products p = new Products();
        
        try{
            p.loadProducts();
            JOptionPane.showMessageDialog(null, "Products Loaded");
            
        }
        catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        }
        
        String sSearch = JOptionPane.showInputDialog(null,"Enter ID to search: ");
        
        if(sSearch != null){
            String sResult = p.searchProducts(sSearch);
            JOptionPane.showMessageDialog(null, sResult);
        }
    }
}
