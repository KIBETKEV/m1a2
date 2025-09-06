/*
Class: Integer Calculator
Function: Received two integers in the command line and print the max and min values
Assignment by : Mihai Boicu
Author: Kelvin Ngeno on Sept 5, 2025
 */


 public class P121IntCalculator{
    public static void main(String [] args){
        //Define two integers
        int a =7;
        int b = 6;
        //Compute basic operations
        int additiveInverse = -a;
        int sum =a+b; 
        int difference = a-b;
        int quotient = a / b;
        int reminder = a% b;
        //print minimum and maximum for any int values
        System.out.println("Minimum int value accepted: " + Integer.MIN_VALUE);
        System.out.println("Maximum int value accepted: " + Integer.MAX_VALUE);
        //print the numbers
        System.out.println("Program: P121IntCalculator - Kelvin Ngeno - Sept 5, 2025");
        System.out.println("First number is " + a);
        System.out.println("second number is " + b);
        System.out.println("Additive inverse of first number is " + additiveInverse);
        System.out.println("Sum of the numbers is" + sum);
        System.out.println("Difference of the numbers is " + difference);
        System.out.println("Quotient of the numbers is " + quotient);
        System.out.println("Reminder of the numbers is " + reminder);
    }
 }