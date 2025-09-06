/**
 * Class: P124SpecialEquation1
 * Function: Solves the linear equation ax + b = cx + d using provided command line arguments
 * Assignment by: Mihai Boicu
 * Author: Kelvin Ngeno on Sept 5, 2025
 */

 public class P124SpecialEquation1 {

    /**
     * Main method to solve the linear equation ax + b = cx + d.
     * Assumes a and c are not equal, and values are provided via command line.
     * @param args the values of a, b, c, and d in order
     */
    public static void main(String[] args) {
        // Start with program title and author info
        System.out.println("Program: P124SpecialEquation1");
        System.out.println("Author: Kelvin Ngeno");
        System.out.println("Date: Sept 5, 2025\n");

        // Read coefficients a, b, c, d from command line arguments
        double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);
        double c = Double.parseDouble(args[2]);
        double d = Double.parseDouble(args[3]);

        // Solve the equation ax + b = cx + d → (a - c)x = (d - b)
        double x = (d - b) / (a - c);

        // Display the equation and result
        System.out.println("Program: P124SpecialEquation - Kelvin Ngeno - Sept 5, 2025");
        System.out.println("Solving equation: ax + b = cx + d");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);
        System.out.println("Solution x = " + x);
    }
}
