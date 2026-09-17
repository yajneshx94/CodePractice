package excercise;

import java.util.Scanner;

public class SimpleIntrest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		System.out.print("Enter the Principal : ");
		int p = in.nextInt();
		System.out.print("Enter the Time : ");
		int t = in.nextInt();
		System.out.print("Enter the Rate : ");
		float r = in.nextFloat();
		
		double temp = p*t*r;
		double simp = temp/100;
		
		System.out.print("based in your inputs SIMPLE INTEREST is " + simp);
		
in.close();
	}

}
