/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter your word or phrase:");
		String phrase = sc.nextLine();
		String Sponged = Sponge(phrase);
		System.out.println("Here is your phrase Sponged");
		System.out.println(Sponged);
		
	}
	public static String Sponge(String unsponged) {
		String result = ("");
		for(int i=0;i < unsponged.length();i++){
			String letter = unsponged.substring(i, i+1);
			if (i % 2 == 0) {
				result += letter.toUpperCase();
			}
			if (i % 2 == 1) {
				result += letter.toLowerCase();
			}
		}
		return result;
	}
		
}
