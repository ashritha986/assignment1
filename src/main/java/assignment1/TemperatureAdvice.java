package assignment1;
import java.util.Scanner;

public class TemperatureAdvice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter temperature");
        int temp = sc.nextInt();
        if(temp>35) {
        	System.out.println("Very Hot");
        	
        }
        else if(temp>=24 && temp<=35) {
        	System.out.println("Warm");
        	
        }
        else if(temp>=15 && temp<24) {
        	System.out.println("Cool");
        	
        }
        else {
        	System.out.println("Cold");
        }
	}

}
