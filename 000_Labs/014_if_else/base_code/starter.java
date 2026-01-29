/*
 *	Author: Amil Shibu 
 *  Date: 09/18/2025
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.println("Pick a number between 1-1000: ");
		int int1 = sc.nextInt();
		int x = (int)(Math.random()* 1000);
		//This next part is the actual if statments
		if (int1==x) {
			System.out.println("You guessed the number! The number was "+x+".");
		}
		else {
			System.out.println("Your number wasn't the random number. The number was " + x+".");
		}
	}
}
