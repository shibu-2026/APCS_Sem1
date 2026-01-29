/*
 * Author: Amil 
 * Date: 10/10/25
 */

import java.util.Scanner;

class starter {

    public static double pow(double a, double b) {
        double c = 1;
        double d = 1;
        while (c <= b) {
            d = d * a;
            c = c + 1;
        }
        return d;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("What is your base number? ");
        double base = sc.nextDouble();
        double exponent = 0;


        while (true) {
        System.out.println("What is your exponent number? (Please select a number greater than 1.) ");
        exponent = sc.nextDouble();

         if (exponent > 1) {
         break;
            } 
            else {
            		System.out.println("Please enter a number greater than 1.");
            }
        }

        double answer = pow(base, exponent);
        System.out.println("Result: " + answer);
    }
}
