package assignment1;
import java.util.Scanner;

public class ExamResult{
    public static void main(String args[]){
    	
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter marks");
    	int marks = sc.nextInt();
    	System.out.println("Enter attendence percentage");
    	int attendence = sc.nextInt();
      
       if(marks>=50 && attendence>=75){
           System.out.println("Pass");
       }
       
       
       else{
          System.out.println("Fail");
       }
    }
}
