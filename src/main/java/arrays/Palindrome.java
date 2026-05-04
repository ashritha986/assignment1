package arrays;


public class Palindrome {

	public static void main(String[] args) {
		 int array[] = {3,4,5,2,2,5,4,3};
		 int n = array.length;
		 boolean palindrome = false;
		 for(int i=0; i < array.length; i++) {
			 if(array[i] == array[n-1]) {
			 n--;
			 palindrome = true;
			 
		 }
			 else {
				 palindrome = false;
			 }		 
	}
		 if(palindrome) {
		 System.out.println(" the array is palindrome");
		 }
		 else {
			 System.out.println(" the array is not a palindrome");
		 }
	}
}
