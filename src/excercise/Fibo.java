package excercise;

import java.util.Scanner;

public class Fibo {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		/*
		 * Fibonacci series is The Fibonacci series is a sequence of numbers where:
                                        
                                        First term = 0
                                        Second term = 1 , sum of two preceding terms.
                0,1 --> 0+1 = 1 --> 0,1,1 --> 1+1 = 2 --> 0,1,1,2 --> 1+2 = 3 --> 0,1,1,2,3 --> 2+3 = 5 --> 0,1,1,2,3,5             
		 */
		int a = 0;
		int b = 1;
		int c = 2;
		if(n==0) {
			System.out.println( "you entered 0");
		}else {
		while(c <= n) {     // if n was 0 
			int temp = b;
			b = a+b;
			a = temp;
			c++;
		}
 
		System.out.println("the Fibo number is " + b);
	}in.close();
	}

}
