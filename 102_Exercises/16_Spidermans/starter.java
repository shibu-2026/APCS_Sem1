/*
	Author: Amil S
	Date: 10/27/2025
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Spiderman tm = new Spiderman("Tobey Maguire", 48, "Green Goblin");
		Spiderman ag = new Spiderman("Andrew Garfield", 40 ,"Electro");
		Spiderman th = new Spiderman("Tom Holland", 27, "The Vulture");
		//new spiderman
		Spiderman mm = new Spiderman();
		mm.setName("Miles Morales");
		mm.setAge(18);
		mm.setVillian("Prowler");
		
		//fight
		mm.fight();
		mm.printArt();
	} 
}
