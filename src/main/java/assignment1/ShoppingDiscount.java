package assignment1;

import java.util.Scanner;

public class ShoppingDiscount{
    public static void main(String args[]){
    	Scanner sc = new Scanner(System.in);
    	System.out.println("enter purchase amount");
    	int purchaseAmt = sc.nextInt();
        int discount;
        if(purchaseAmt>=1000 && purchaseAmt<3000){
            discount = 10*purchaseAmt/100;
            System.out.println("total discount is "+discount);
            System.out.println("new amount is "+(purchaseAmt-discount));
        }
        else if(purchaseAmt>=3000 && purchaseAmt<5000){
            discount = 20*purchaseAmt/100;
            System.out.println("total discount is "+discount);
            System.out.println("new amount is "+(purchaseAmt-discount));
        }
        else{
            discount = 30*purchaseAmt/100;
            System.out.println("total discount is "+discount);
            System.out.println("new amount is "+(purchaseAmt-discount));
        }
    }
}
