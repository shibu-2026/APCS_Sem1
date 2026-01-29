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
		System.out.println("Please input your first number.");
		int int1 = sc.nextInt();
		System.out.println("Please input your second number.");
		int int2 = sc.nextInt();
		System.out.println("Please input your third number.");
		int int3 = sc.nextInt();
		if((int1>int2) && (int1 > int3)){
			System.out.println("Your first number is the biggest of the three.");
		}
		if((int2>int1) && (int2>int3)) {
			System.out.println("Your Second number is the biggest of the three.");
		}
		if((int3>int1) && (int3>int2)) {
			System.out.println("Your Third number is the biggest of the three.");
		}
	}
}
