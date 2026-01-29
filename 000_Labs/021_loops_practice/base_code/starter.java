/*
 *	Author:  Amil Shibu
 *  Date: 10/09/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int x = (int)(Math.random() * 1000 + 1);
		System.out.print("Please enter a number between 1 and 1000:");
		int guess = sc.nextInt();
		
		while(guess != x ){
			if(guess > x) {
				System.out.println("Your number was too high, guess again.");
				guess = sc.nextInt();
				
			}
				else if (guess < x){
			System.out.println("Your number was too low, guess again.");
				guess = sc.nextInt();
			}
			else if (x==guess) {
				System.out.println("You guessed the number!!");
				break;
				
			}
		}
	
		// Your code goes below here



		
	}
}
