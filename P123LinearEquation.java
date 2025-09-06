
/*
Class: P123LinearEquation  
Function: prints the equation, coefficients and solution for x
Assignment by: Mihai Boicu  
Author: Kelvin Ngeno on Sept 5, 2025  
*/


public class P123LinearEquation {
    /*
     * Solve linear euation where ax+b=c where a.b and c are provided as arguments
     * Assuming x is not = 0, print the solution
     */
    public static void main(String[] args) {
    //Read coefficients a, b and c from command line 
    double a = Double.parseDouble(args [0]);
    double b = Double.parseDouble(args [1]);
    double c = Double.parseDouble(args [2]);

    //compute the solution 
    double x = (c-b) / a;

    //print the solution
    System.out.println("Program: P123LinearEquation - Kelvin Ngeno - Sept 5, 2025");

    System.out.println("Solve ax + b = c");
    System.out.println("a = " +a);
    System.out.println("b = " +b);
    System.out.println("c = " +c);
    System.out.println("Solution x = " + x);


    }
}
