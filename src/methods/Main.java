package methods;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		System.out.println("enter the two val outside the func: ");
		int t = in.nextInt();
		int y = in.nextInt();
		int res = sum(t,y);
		System.out.println("Sum is " + res);
		
in.close();
	}

	static int sum (int a, int b) {
	
		return a+b;
	}
	
}


