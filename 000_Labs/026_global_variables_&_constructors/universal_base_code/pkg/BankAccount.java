/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
private String owner;
private int Accountnumber;
private double balance;
private boolean isActive;
private static int nextAccountNumber;


	// -------CONSTRUCTORS-------
	public BankAccount(){
		nextAccountNumber = (int)(Math.random()*951 + 50);
		owner = "unknown";
		Accountnumber = nextAccountNumber;
		balance = 0.0;
		isActive = true;
	
	}
	public BankAccount(String owner){
		owner = owner;
		balance = 0.0;
		isActive = true;
		Accountnumber = nextAccountNumber;
		
	}
	public BankAccount(String owner, double intialdeposit){
		owner = owner;
		balance = intialdeposit;
		isActive = true;
		Accountnumber = nextAccountNumber;
		
	}

	// -------METHODS-------
	public String getOwner() {
		return owner;
	}
	public int getAccountnumber(){
		return Accountnumber;
	}
	public double getBalance(){
		return balance;
	}
	public boolean isActive(){
		return isActive;
	}
		
	
}