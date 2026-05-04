package assignment1;
import java.util.Scanner;

public class LargestNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first element");
		int num1 = sc.nextInt();
		System.out.println("Enter second element");
		int num2 = sc.nextInt();
		System.out.println("Enter third element");
		int num3 = sc.nextInt();
		
	    if(num1>num2) {
	    	if(num1>num3) {
	    	System.out.println("The largest of three numbers "+num1);
	         }
	    	else {
	    		System.out.println("The largest of three numbers "+num3);
	         }
	    }
	    	else {
	    		if(num2>num3) {
	    			System.out.println("The largest of three numbers "+num2);
	    			
	    		}
	    		else {
	    			System.out.println("The largest of three numbers "+num3);
	    		}
	    	} 
        }
	}
