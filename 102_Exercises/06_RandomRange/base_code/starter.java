/*
 *	Author:Amil Shibu
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter 2 numbers to create a range for your random number."); 
		System.out.println("Please enter an integer: ");
		int numberone = sc.nextInt();
		System.out.println("Please enter your second integer (Bigger than the first): ");
		int numbertwo = sc.nextInt();
	
		if (numberone>=numbertwo) {
			System.out.println("Your Second variable can not be smaller than your first! ");
			System.out.println("Please enter another variable for your second number");
			numbertwo = sc.nextInt();
		}
		else {
					System.out.println("Your range is "+numberone+" to "+numbertwo+".");
		System.out.println("Here are 5 numbers in that range:");
		System.out.print((int)(Math.random() * (numbertwo-numberone)+ numberone)+", ");
		System.out.print((int)(Math.random() * (numbertwo-numberone)+ numberone)+", ");
		System.out.print((int)(Math.random() * (numbertwo-numberone)+ numberone)+", ");
		System.out.print((int)(Math.random() * (numbertwo-numberone)+ numberone)+", ");
		System.out.println((int)(Math.random() * (numbertwo-numberone)+ numberone));
		
		}
	
		
	}
}
