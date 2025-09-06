/**
 * Class: P126TwoDices
 * Function: Simulates a roll of two six-sided dice and prints the results
 * Assignment by: Mihai Boicu
 * Author: Kelvin Ngeno on Sept 5, 2025
 */

 public class P126TwoDices {
//roll of two six-sided dice and prints the sum of results
    public static void main(String[] args) {

        // Generate Dice Rolls range from 1 to 6 (inclusive)

        int dice1 = 1 + (int)(Math.random() * 6);
        int dice2 = 1 + (int)(Math.random() * 6);

        // Print Results
        System.out.println("Program: P125RandomGenerator - Kelvin Ngeno - Sept 5, 2025");
        System.out.println("First dice roll: " + dice1);
        System.out.println("Second dice roll: " + dice2);
        System.out.println("Total roll: " + (dice1 + dice2));
    }
}
