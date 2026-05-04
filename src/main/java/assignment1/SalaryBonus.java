package assignment1;
import java.util.Scanner;

class SalaryBonus {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.println("Enter the salary amount");
    	int salary = sc.nextInt();
  
    	System.out.println("Enter the years of experience");
    	int experience = sc.nextInt();
    	
		   if(experience<1){
		       System.out.println("bonus amount is nill");
		   }
		    else if(experience>=1 && experience<=4 ){
		        int bonus = salary*5/100;
		         System.out.println("bonus amount is "+bonus);
		           System.out.println("total new salary "+(salary+bonus));
		    }
		   else if(experience>=5 && experience<10 ){
		        int bonus = salary*10/100;
		         System.out.println("bonus amount is "+bonus);
		           System.out.println("total new salary "+(salary+bonus));
		    }
		 
		    else{
		        int bonus = salary*20/100;
		         System.out.println("bonus amount is "+bonus);
		           System.out.println("total new salary "+(salary+bonus));
		    }
		    }
		}

