/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		 int [] arr = new int [1001];
		 int a = 0;
		 int x = 3;
		 while (a<arr.length){
		 	arr[a]=x;
		 	x=x+3;
		 	a++;

		 }
		 
		 a=0;
		 while (a<arr.length) {
		 	System.out.print(arr[a]);
		 	a++;
		 }

	}
}
