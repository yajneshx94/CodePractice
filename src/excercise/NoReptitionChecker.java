package excercise;

import java.util.Scanner;

public class NoReptitionChecker {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int num = in.nextInt();
		System.out.print("Enter the target: ");
		int target = in.nextInt();
		
		int count = 0;
		while(count <= num) {
			
			int rem = num%10;    // gets the last digit
			if (rem == target) {
				count++;
			}
			num = num/10;   // removes the last digit
		}
		
		System.out.println(count);
in.close();
	}

}
