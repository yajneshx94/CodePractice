package basics;

import java.util.Scanner;


public class Inputs {

	public static void main(String[] args) {
		// Scanner variable_name = new Scanner(System.in);
		Scanner input = new Scanner(System.in);
		System.out.print("Please Enter your Rollno : ");
		int rollno = input.nextInt();
		System.out.println("your roll number is " + rollno);
		
		input.close();

	}

}
