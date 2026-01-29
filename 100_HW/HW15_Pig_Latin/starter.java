/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;


class starter {
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a sentence: ");
		String a = sc.nextLine();
		while(a.indexOf(" ") != - 1) {
			String word = a.substring(0, a.indexOf(" "));
			a = a.substring(a.indexOf(" ") + 1);
			//pig latin
			System.out.print(piglatin(word));
		}
		System.out.print(piglatin(a));
	

}
		public static String piglatin(String eng) {

			if (eng.substring(0,1).equals("a") || eng.substring(0,1).equals("e") || eng.substring(0,1).equals("o") || eng.substring(0,1).equals("u") || eng.substring(0,1).equals("i")) {
			return eng + "-way";
		}
		else {
			return eng.substring(1) + eng.substring(0) + "-ay";
		}
	}
}