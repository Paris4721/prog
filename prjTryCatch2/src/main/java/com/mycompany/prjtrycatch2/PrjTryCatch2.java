/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjtrycatch2;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjTryCatch2 {

    public static void main(String[] args) {
        
        Dice d = new Dice();
        String sGuess = JOptionPane.showInputDialog(null, "Guess or enter 0 to quit: ");
        int iGuess = Integer.parseInt(sGuess);
        while(iGuess != 0){
        if (iGuess<1||iGuess>6){
            JOptionPane.showMessageDialog(null,"Guess must be between 1 and 6");
        }else if(d.isCorrect(iGuess)){
            JOptionPane.showMessageDialog(null, "You guessed correctly");
        }else {
            JOptionPane.showMessageDialog(null, "You guessed incorrectly the number was " + d.getNum());
        }  
         d = new Dice();
         sGuess = JOptionPane.showInputDialog(null, "Guess or enter 0 to quit: ");
         iGuess = Integer.parseInt(sGuess);
        }
    }
}
