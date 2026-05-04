package assignment1;
import java.util.Scanner;

public class TicketPrice{
    public static void main(String args[]){
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter your age");
	      int age = sc.nextInt();
	      if(age<12){
	          System.out.println(" The ticket amount for children is 100 rupees");
	      }
	      else if(age>12 && age< 60){
	          System.out.println(" The ticket amount for adult is 200 rupees");
	      }
	      else{
	          System.out.println(" The ticket amount for senior citizens is 120 rupees");
	      }
	    }
	}