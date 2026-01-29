/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.println("Would you like to be a Wizard, Warrior or Rogue?"); 
		String name = sc.nextLine();
		if (name.equals("Wizard")) {
			System.out.println("You've chosen the Wizard! Excelsior!");
		}
		if (name.equals("Warrior")) {
			System.out.println("You've chosen the Warrior! For honor!");
		}
		if (name.equals("Rogue")) {
			System.out.println("You've chosen the Rogue! How cunning!");
		}
			if (name.equals("wizard")) {
			System.out.println("You've chosen the Wizard! Excelsior!");
		}
		if (name.equals("warrior")) {
			System.out.println("You've chosen the Warrior! For honor!");
		}
		if (name.equals("rogue")) {
			System.out.println("You've chosen the Rogue! How cunning!");
		}
	else if (name.equals("")) {
		System.out.println("You've decided not to chose a role. Rerun program.");
	}	
	}
}
