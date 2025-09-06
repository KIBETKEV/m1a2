/**
 * Class: P1245RandomGenerator
 * Function: Generates random number between 0 (inclusive) and 1(exclusive). 
 * Assignment by: Mihai Boicu
 * Author: Kelvin Ngeno on Sept 5, 2025
 */

 public class P125RandomGenerator {
//Generates random number between 0 (inclusive) and 1(exclusive). 
public static void main(String[] args) {
    //read command line values
    double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);
        int m = Integer.parseInt(args[2]);
        int n = Integer.parseInt(args[3]);

    //Generate numbers
    // Random double in [0, 1)
    double real1 = Math.random();

        // Random double in [0, a)
        double real2 = Math.random() * a;

        // Random double in [a, b)
        double real3 = a + Math.random() * (b - a);

        // Generate Integer Random Numbers 

        // Integer in [0, m)
        int int1 = (int)(Math.random() * m);

        // Integer in [0, m]
        int int2 = (int)(Math.random() * (m + 1));

        // Integer in [1, m]
        int int3 = 1 + (int)(Math.random() * m);

        // Integer in [m, n]
        int int4 = m + (int)(Math.random() * (n - m + 1));

        // Print Output 

        System.out.println("Program: P125RandomGenerator - Kelvin Ngeno - Sept 5, 2025");

        System.out.println("Real random in [0, 1): " + real1);
        System.out.println("Real random in [0, a): " + real2);
        System.out.println("Real random in [a, b): " + real3);

        System.out.println("Int random in [0, m): " + int1);
        System.out.println("Int random in [0, m]: " + int2);
        System.out.println("Int random in [1, m]: " + int3);
        System.out.println("Int random in [m, n]: " + int4);
        

    }
}



