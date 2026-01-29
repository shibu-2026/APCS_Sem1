/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your name?");
		String name = sc.nextLine();
		System.out.println("What is your title? Ex: Slayer of Dragons");
		String title = sc.nextLine();
		System.out.println("Would you like to be a Wizard, Warrior or Rogue?");
		String role = sc.nextLine();
	 if (role.equals("Wizard")|| (role.equals("wizard"))) {
			System.out.println("You've chosen the Wizard! Excelsior!");
		}
		else if (role.equals("Warrior")|| (role.equals("warrior"))) {
			System.out.println("You've chosen the Warrior! For honor!");
		}
		else if (role.equals("Rogue")|| (role.equals("rogue"))) {
			System.out.println("You've chosen the Rogue! How cunning!");
		}	
		else {
		System.out.println("You've decided not to chose a role. Rerun program.");	
		}
		
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		System.out.println("    ");
		int points = 20;
		System.out.println("You have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.");
		System.out.println("    ");
		System.out.print("Strength (1-10): ");
		int Strength = sc.nextInt();
		int points2 = (points-Strength);
	if (Strength > 10 || Strength < 0) {
			System.out.println("Please input a value within the range of 1-10");
		}
		else if (Strength < 10 && Strength > 0); {
			
			System.out.println("You have "+points2+ " points left to spend.");
		}
		
		//Dex
		System.out.println("    ");
			System.out.print("Dexterity (1-10): ");
		int Dex = sc.nextInt();
		int points3 = (points2-Dex);
	if (Dex > 10 || Dex < 0) {
			System.out.println("Please input a value within the range of 1-10");
		}
		else if (Dex < 10 && Dex > 0); {
			
			System.out.println("You have "+points3+ " points left to spend.");
		}
		//intell
		System.out.println("    ");
			System.out.print("Intelligence (1-10): ");
		int Smart = sc.nextInt();
			int points4 = (points3-Smart);
	if (Smart > 10 || Smart < 0) {
			System.out.println("Please input a value within the range of 1-10");
		}
		else if (Smart < 10 && Smart > 0); {
		
			System.out.println("You have "+points4+ " points left to spend.");
		}
		//charisma
		System.out.println("    ");
			System.out.print("Charisma (1-10): ");
		int Charisma = sc.nextInt();
		int points5 = (points4-Charisma);
	if (Charisma > 10 || Charisma < 0) {
			System.out.println("Please input a value within the range of 1-10");
		}
		else if (Charisma < 10 && Charisma > 0); {
			
			System.out.println("You have "+points5+ " points left to spend next time.");
		}
		System.out.println("    ");
		System.out.println("You are "+name+", The "+title+" of CVHS.");
		System.out.println("You're a Wizard with the following stats!");
		System.out.println("Strength- "+Strength);
		System.out.println("Dexterity- "+ Dex);
		System.out.println("Intelligence- "+ Smart);
		System.out.println("Charisma- "+ Charisma);
		System.out.println("    ");
		System.out.println("Good luck on your adventure "+ name+".");
		
	}
}
