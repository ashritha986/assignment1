package assignment1;
import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int number = sc.nextInt();
		if(number==0) {
			System.out.println("ZERO");
		}
		else if(number%2==0) {
			System.out.println("Even");
    	   }
		else {
			System.out.println("Odd");
		}
       }

}
