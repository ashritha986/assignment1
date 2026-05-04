package assignment1;
import java.util.Scanner;

public class SimpleCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number");
		int n1 = sc.nextInt();
		System.out.println("Enter second number");
		int n2 = sc.nextInt();
		System.out.println("Enter operation to perform");
		String ch = sc.next();
	switch(ch) {
	 case "+":
    	 System.out.println("The addition of two numbers is: "+(n1+n2));
    	 break;
     case "-":
    	 System.out.println("The subtraction of two numbers is: "+(n1-n2));
    	 break;
     case "*":
    	 System.out.println("The multiplication of two numbers is: "+(n1*n2));
    	 break;
     case "/":
    	 System.out.println("The division of two numbers is: "+(n1/n2));
    	 break;
     default :
    	 
    	 System.out.println("Invalid Operator");
	}
	}

}
