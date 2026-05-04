package assignment1;
import java.util.Scanner;
public class VotingEligibility {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if(age>=18) {
        	System.out.println("Eligible");
        }
        
        else if(age>100) {
        	System.out.println("Invalid age");
        }
        
        else {
        	System.out.println("Not Eligible");
        }
        
    }

}
