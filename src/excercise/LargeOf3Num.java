package excercise;

import java.util.Scanner;

public class LargeOf3Num {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		int a = in.nextInt();
		int b = in.nextInt();
		int c = in.nextInt();
		
		int max = a;
		if(b > a) {
			max = b;
		}
		if(c > a) {
			max = c;
		}
		
		System.out.println("the Max Value is " + max);
in.close();
	}

}
