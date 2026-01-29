/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int money = 100;
		
		System.out.println("Slot Machine Rules: ");
		System.out.println("1. Each player starts with " + money + ".");
		System.out.println("2. Input a wager less than your total amount of money.");
		System.out.println("3. The slot machine will roll 3 numbers.");
		System.out.println("   a. If two numbers match, you double your money.");
		System.out.println("   b. If three numbers match, you triple your money.");
		System.out.println("   c. If none match, you lose your money.");
		System.out.println("--------------------------------------------------------");
		System.out.println(" ");
		
		System.out.println("Would you like to play the slots? (Yes/yes/Y/y) :");
		String response = sc.nextLine();
		
		while ((response.equals("Yes") || response.equals("yes") || response.equals("Y") || response.equals("y")) && money > 0) {
			
			System.out.println("You have $" + money + ". How much would you like to wager?");
			int wager = sc.nextInt();
			
			while (wager > money || wager <= 0) {
				System.out.print("You only have $" + money + "! Please enter a number between 1 and " + money + ": $");
				wager = sc.nextInt();
			}
			
			// slots
			System.out.println(" ");
			System.out.println("Great! Let's play!");
			System.out.println("Your rolls are: ");
			int roll1 = (int)(Math.random() * 10);
			int roll2 = (int)(Math.random() * 10);
			int roll3 = (int)(Math.random() * 10);
			
			System.out.print(roll1);
			System.out.print("|");
			System.out.print(roll2);
			System.out.print("|");
			System.out.println(roll3);
			
			if (roll1 == roll2 && roll2 == roll3) {
				System.out.println("Three match! You win triple your wager!");
				money += wager * 2;
			}
			else if (roll1 == roll2 || roll1 == roll3 || roll2 == roll3) {
				System.out.println("Two match! You win double your wager!");
				money += wager;
			}
			else {
				System.out.println("No matches. You lose your wager.");
				money -= wager;
			}
			
			System.out.println("You now have $" + money + ".");
			
			if (money <= 0) {
				System.out.println("You're out of money! Game Over!");
				break;
			}
			
			sc.nextLine(); // clear input buffer
			System.out.println("Would you like to play again? (Yes/yes/Y/y) :");
			response = sc.nextLine();
		}
		
		// exit message
		if (money > 0) {
			System.out.println("Sad to see you go! You still have $" + money + " left. Come again soon! Thanks!");
		}
	}
}
