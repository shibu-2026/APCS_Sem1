/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        double item1Price = 5.50;
        double item2Price = 6.25;
        double item3Price = 20.50;
        
        System.out.println("😋 Welcome to Totality Teriyaki 😋");
        System.out.println("Here's our menu:");
        System.out.println("🐔 Chicken Teriyaki Bowl - $" + item1Price);
        System.out.println("🐮 Beef Teriyaki Bowl - $" + item2Price);
        System.out.println("💉݁ Mystery Meat -  $"+ item3Price);
        System.out.println();
        
        System.out.println("What's the name for your order?");
        String name = sc.nextLine();
        System.out.println();
        
        System.out.println("How many Chicken Teriyaki Bowls would you like?");
        int quantity1 = sc.nextInt();
        
        System.out.println("How many Beef Teriyaki Bowls would you like?");
        int quantity2 = sc.nextInt();
        
        System.out.println("How many Chunks of Mystery Meat would you like?");
        int quantity3 = sc.nextInt();
        
        double total1 = item1Price * quantity1;
        double total2 = item2Price * quantity2;
        double total3 = item3Price * quantity3;
        double total = total1 + total2 + total3;
        
        System.out.println();
        System.out.println("Your Current Total is: $" + total);
        System.out.println("What Percent would you like to tip?");
        double tipPercent = sc.nextDouble();
        double tip = total * (tipPercent/100);
        double grandTotal = tip + total;
        
        System.out.println("🧾" + name + "'s Receipt:");
        System.out.println(quantity1 + " x Chicken Teriyaki Bowls = " + total1);
        System.out.println(quantity2 + " x Beef Teriyaki Bowls = " + total2);
        System.out.println(quantity3 + " x Chunks of Mystery Meat = " + total3);
        System.out.println("Tip " + "("+tipPercent+")" + " = " + tip);
        System.out.println("Grand Total = " + grandTotal);
	}
}
