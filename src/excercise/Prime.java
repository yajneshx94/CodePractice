package excercise;

import java.util.Scanner;

public class Prime{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n = in.nextInt();
		int c = 2;
		boolean isprime = true;
		if (n == 0 || n == 1 ) {
			System.out.println("need a valid number ");
		}else {
		while(c*c <= n) {
			if(n % c == 0) {
				isprime = false;
				break;
			}
			c++;
		}
		
		if(isprime) {
			System.out.println("it is a prime number");
		}else {
			System.out.println("not a prime number");
		}

	}
		in.close();

}
}
