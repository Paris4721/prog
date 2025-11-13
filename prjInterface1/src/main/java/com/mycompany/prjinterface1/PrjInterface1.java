/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjinterface1;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjInterface1 {

    public static void main(String[] args) {
        Rectangle r = new Rectangle(5,10);
        Circle c = new Circle(3);
        
        
        JOptionPane.showMessageDialog(null,"Rectangle area: " + r.getArea());
        JOptionPane.showMessageDialog(null,"Circle area: " + c.getArea());
        
        Rectangle r1 = new Rectangle(5,10);
        Circle c1 = new Circle(3);
    }
}
