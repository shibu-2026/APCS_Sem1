/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		int problem1 = Math.max(13 - 6 * 11, 30 % 7 * (-2));
		System.out.println("Maximum = "+problem1);
		double problem2 = Math.sqrt(3 * 8 + 31 % 7);
		System.out.println("Squareroot = "+problem2);
		double problem3 = Math.pow(37 / 3, 35 % 21);
		System.out.println("Power = "+problem3);
		double problem4 = Math.max(Math.pow( 2,14%3),Math.sqrt ( 2*6) );
		System.out.println("Max = "+problem4);
		
		
	}
}
