/* 
    Lecture note example - Methods
*/
import java.util.Scanner;

class LectureMethod{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        System.out.println("Number 1: ");
        int num1 = sc.nextInt();
        System.out.println("Number 2: ");
        int num2 = sc.nextInt();
        
        add(num1, num2);
        
        
        int y = square(num2);
        System.out.println(y);
        
        
        int z = absolute(num1);
        System.out.println(z);
        
	}
	public static int absolute(int value){
	    if(value < 0) {
	        return value * (-1);
	    }
	    else {
	        return value;
	    }
	}
	
	
	
	
	public static int square(int a){
	    int answer = a * a;
	    return;
	 
	}
	    

	
	public static void add(int a, int b) {
	    int sum = a+b;
	    System.out.println(sum);
	    return;
	}
	
	
	
}
