/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee Dwight = new Employee(1987,"Dwight","Schrute",4416.66);
				Dwight.raiseSalary(50);
		Dwight.employeeToString();

		
		Employee Jim = new Employee(2474,"Jim","Halpert",4416.66);
				Jim.raiseSalary(50);
		Jim.employeeToString();

		
		Employee Pam = new Employee(2011,"Pam","Beesly",2250);
				Pam.raiseSalary(50);
		Pam.employeeToString();

		
		Employee Amil = new Employee(1234,"Amil","Shibu",1000000);
				Amil.raiseSalary(50);
		Amil.employeeToString();

		System.out.println("Annual Salary: "Dwight.getAnnualSalary());
		System.out.println("Annual Salary: "Jim.getAnnualSalary());
		System.out.println("Annual Salary: "Pam.getAnnualSalary());
		System.out.println("Annual Salary: "Amil.getAnnualSalary());

		;
	}
}
