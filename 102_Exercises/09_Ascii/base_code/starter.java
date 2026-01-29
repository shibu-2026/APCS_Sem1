/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		System.out.println("Do you want an Animal, Object or Face?");
		String choice = sc.nextLine();
		if (choice.equals("Animal") || (choice.equals("animal"))) {
			System.out.println("Congrats, you got a dog!");
			System.out.println(" ");
			System.out.println("__      __" );
			System.out.println("\\/------\\/ ");
			System.out.println(" \\ 0  0 / ");
			System.out.println("  \\    / ");
			System.out.println("   \\__/ ");
			System.out.println("    \\/");
		}
		else if (choice.equals("Object") || choice.equals("object")) {
			System.out.println("Congrats, you got a pencil! ");
			System.out.println(" ");
			System.out.println(" /\\");
			System.out.println("/  \\");
			System.out.println("|  |");
			System.out.println("|  |");
			System.out.println("|  |");
			System.out.println("|  |");
			System.out.println("|  |");
			System.out.println("|  |");
			System.out.println("|  |");
			System.out.println("|__|");
			System.out.println("|  |");
			System.out.println("|--|");
			System.out.println("|__|");
		}
		else if (choice.equals("Face") || choice.equals("face")) {
			System.out.println(" ");
			System.out.println(" ________");
			System.out.println("|________| ");
			System.out.println(" ");
			System.out.println(" o      o");
			System.out.println(" ");
			System.out.println(" __________ ");
			System.out.println("   |_|  |_|");
		}
	}
}
