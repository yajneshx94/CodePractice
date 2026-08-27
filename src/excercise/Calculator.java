package excercise;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		int ans = 0;
		
		while(true) {
			
			System.out.print("Enter the Operator \"+,-,*,/,%\" : ");
			char op = in.next().trim().charAt(0);
			
			if(op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
				
				System.out.print("\nEnter number 1: ");
				int num1 = in.nextInt();
				System.out.print("\nEnter number 2: ");
				int num2 = in.nextInt();
				
				if(op == '+') {
					ans = num1+num2;
				}
				if(op == '-') {
					ans = num1-num2;
				}
				if(op == '*') {
					ans = num1*num2;
				}
				if(op == '/') {
					if(num2 != 0) {
						ans = num1/num2;
					}else {
						System.out.println("Enter a Non Zero number!!");
					}
				}
				if(op == '%') {
					ans = num1%num2;
				}
				System.out.println("your answer is " + ans);
			}
			else if (op == 'x' || op == 'X') {
					System.out.println("you entered EXIT!");
					break;
				}
			else {
					System.out.println("invalid operation!");
			}
		}
in.close();
	}

}
