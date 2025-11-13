/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjtrycatch2;

import java.util.Random;

/**
 *
 * @author lab_services_student
 */
class Dice {
     private int iNum;
    
    public Dice(){
        Random rand = new Random();
        iNum = rand.nextInt(6)+1;
    }
    public boolean isCorrect(int iGuess){
        return iGuess == iNum;
    }
    public int getNum(){
        return iNum;
    }
}
