package assignment1;
import java.util.Scanner;
public class StudentGrades {

	public static void main(String[] args) {
		System.out.println("Enter the marks of student");
		Scanner sc = new Scanner(System.in);
		int marks = sc.nextInt();
		if(marks>=90) {
			System.out.println("The student's grade is A");
		}
		else if(marks<=89 && marks>=75) {
			System.out.println("The student's grade is B");
		}
		else if(marks<=74 && marks>=50) {
			System.out.println("The student's grade is C");
		}
		else {
			System.out.println("The student is Fail");
		}

	}

}
