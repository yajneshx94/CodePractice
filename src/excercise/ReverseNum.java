package excercise;

import java.util.Scanner;

public class ReverseNum {

	public static void main(String[] args) {
		
		
		Scanner in = new Scanner(System.in);
		System.out.print("Enter the numbers : ");
		int n = in.nextInt();
		
		int r = 0;
		int l;
		/*
		 *  n = 1245
		 *  l = 1245%10 --> 5 
		 *  r = 0*10 + 5 --> 0+5 --> 5 
		 *  n = 1245/10 --> 124
		 *  
		 *  n = 124
		 *  l = 124%10 --> 4
		 *  r = 5*10 + 4 --> 50+4 --> 54
		 *  n = 124/10 --> 12
		 *  
		 *  n = 12
		 *  l = 12%10 --> 2
		 *  r = 54*10 + 2 --> 540+2 --> 542
		 *  n = 12/10 -> 1
		 *  
		 *  n = 1
		 *  l = 1%10 --> 1
		 *  r = 542*10 + 1 --> 5420 + 1 --> 5421
		 *  n = 0
		 *  
		 *  while( n!=0 ) --> 0 != 0 fails exit while loop prints r (reversed digit)
		 */
		while (n != 0) {
			l = n%10;
			r = r*10 + l;
			n = n/10;
		}
		
		System.out.println(r);
in.close();
	}

}
