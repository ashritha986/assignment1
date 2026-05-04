package assignment1;
import java.util.Scanner;

public class LoginValidation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your username");
		String userName = sc.next();
		System.out.println("Enter your password");
		String password = sc.next();
		if(userName.equals("admin") && password.equals("1234")) {
			System.out.println("Login Successfull");
		}
		else{
			System.out.println("Invalid Credentials");
		}
      
	}

}
