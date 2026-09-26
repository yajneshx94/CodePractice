package methods;

import java.util.Scanner;

public class PrimeMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		
		System.out.println(isprime(n));
		in.close();
	}
	
	static boolean isprime(int n) {
		boolean prime = true;
		int c = 2;
		while (c*c <= n) {
			if( n%c == 0) {
				prime = false;
				break;
			}
			c++;
		}
		return prime;
	}

}
