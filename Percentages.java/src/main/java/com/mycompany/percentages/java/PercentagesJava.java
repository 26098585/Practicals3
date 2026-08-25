/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages.java;

/**
 *
 * @author ngobe
 */
public class PercentagesJava {

    public static void main(String[] args) {
        double num1 = 5;
        double num2 = 7;
        computePercent(num1, num2);
        computePercent(num2, num1);
       
    }
    public static void computePercent(double num1, double num2){
        double Percent = (num1 / num2)*100;
        System.out.println(num1 +  " is " + Percent + " percent of " + num2);
        
    }
}
