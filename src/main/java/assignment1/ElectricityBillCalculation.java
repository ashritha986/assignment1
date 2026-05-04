package assignment1;
import java.util.Scanner;

public class ElectricityBillCalculation{
    public static void main(String args[]){
    	Scanner sc = new Scanner(System.in);
    	System.out.println("enter number of units");
        int units = sc.nextInt(); 
        int totalBill;
        if(units<=100){
            System.out.println("total current bill "+units*2);
        }
       else if(units<=200){
            System.out.println("total current bill "+units*3);
        }
        else {
            System.out.println("total current bill "+units*5);
        }
    }
}

