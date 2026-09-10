package excercise;

import java.util.Scanner;

public class OddOrEven {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		
		if(n%2 == 1) {
			System.out.println("Odd");
		}else {
			System.out.println("Even");
		}
		
		
in.close();
	}

}
