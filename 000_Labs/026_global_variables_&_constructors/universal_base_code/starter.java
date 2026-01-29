/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BankAccount x = new BankAccount();
		BankAccount y = new BankAccount("Alice");
		BankAccount z = new BankAccount("Bob", 500.0);
		BankAccount u = new BankAccount("Charlie", 1200.0);
		
		
		System.out.println(x.getOwner());
		System.out.println(x.getAccountnumber());
		System.out.println(x.getBalance());
		System.out.println(x.isActive());
		System.out.println("");
				System.out.println(y.getOwner());
		System.out.println(y.getAccountnumber());
		System.out.println(y.getBalance());
		System.out.println(y.isActive());
		System.out.println("");
				System.out.println(z.getOwner());
		System.out.println(z.getAccountnumber());
		System.out.println(z.getBalance());
		System.out.println(z.isActive());
		System.out.println("");
				System.out.println(u.getOwner());
		System.out.println(u.getAccountnumber());
		System.out.println(u.getBalance());
		System.out.println(u.isActive());
	}
}
