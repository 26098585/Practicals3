/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2.java;

/**
 *
 * @author ngobe
 */
import java.util.Scanner;

public class Percentages2Java {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter the second number: ");
        double number2 = input.nextDouble();

        // Calculate first number as a percentage of second number
        computePercent(number1, number2);

        // Calculate second number as a percentage of first number
        computePercent(number2, number1);

        input.close();
    }

    public static void computePercent(double firstNumber, double secondNumber) {

        double percentage = (firstNumber / secondNumber) * 100;

        System.out.println(firstNumber + " is " + percentage
                + " percent of " + secondNumber);
    }
}