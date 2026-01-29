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
		System.out.println("Please input your first number: ");
		int firstnum = sc.nextInt();
		System.out.println("Please input your second number");
		int secondnum = sc.nextInt();
		if (firstnum == secondnum) {
			System.out.println("Your numbers are equal!");
	
		}
		else if (firstnum!=secondnum) {
			System.out.println("Your numbers are diffrent!");
		}
	}
}
