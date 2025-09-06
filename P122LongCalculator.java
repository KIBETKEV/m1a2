
/*
Class: Long Calculator  
Function: Receives two long values and prints basic calculations and range  
Assignment by: Mihai Boicu  
Author: Kelvin Ngeno on Sept 5, 2025  
*/

public class P122LongCalculator {
    public static void main(String[] args) {
        // Start the program with metadata
        System.out.println("Program: Long Calculator");
        System.out.println("Author: Kelvin Ngeno");
        System.out.println("Date: Sept 5, 2025");

        // Define two long values
        long a = 9223372036854775800L;
        long b = 1234567890123456789L;

        // Compute basic operations
        long additiveInverse = -a;
        long sum = a + b;
        long difference = a - b;
        long product = a * b;
        long quotient = a / b;
        long remainder = a % b;

        // Print minimum and maximum values for long
        System.out.println("Minimum long value accepted: " + Long.MIN_VALUE);
        System.out.println("Maximum long value accepted: " + Long.MAX_VALUE);

        // Print the numbers
        System.out.println("First number is: " + a);
        System.out.println("Second number is: " + b);

        // Print results
        System.out.println("Program: P122LongCalculator - Kelvin Ngeno - Sept 5, 2025");
        System.out.println("Additive inverse of first number: " + additiveInverse);
        System.out.println("Sum of the numbers: " + sum);
        System.out.println("Difference of the numbers: " + difference);
        System.out.println("Product of the numbers: " + product);
        System.out.println("Quotient of the numbers: " + quotient);
        System.out.println("Remainder of the numbers: " + remainder);
    }
}