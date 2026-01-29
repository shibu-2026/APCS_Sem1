/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class PooleDwarf {
	private String name;
	private int age;

	public PooleDwarf() {		// Default Constructor
		name = new String("");
		age = 0;
	}

	public PooleDwarf(String name, int age){
		// Complete this constructor
		this.name = name;
		this.age = age;
	}

	/*	Accessor Methods */
	public String getName(){
		return this.name;
	}
 
	public int getAge(){
		return this.age;
	}

	/*	Mutator Methods	*/
	public String setName(String name){
		// Fix this method
		this.name = name;
	}
	
	public void setAge(String age){
		// Fix this method
		return age;
	}

	public boolean isSameName(String name){
		// Complete this method
		return this.name = name;
	}
}

