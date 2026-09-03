package excercise;

import java.util.Scanner;

public class InrToUsd {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		double con;
		
		while (true) {
			
			System.out.print("Enter your converion currency code : ");
			String mode = in.next().trim().toUpperCase();
			
			if(mode.equals("usd") || mode.equals("USD")){
				System.out.print("ENTER YOUR MONEY IN INR : ");
				float inr = in.nextFloat();
				con = inr*0.012;
				System.out.println("converted $" + con);
				break;
			}
			else if(mode.equals("inr") || mode.equals("INR")) {
				System.out.print("ENTER YOUR MONEY IN USD : ");
				float usd = in.nextFloat();
				con = usd*85.75;
				System.out.println("converted Rs " + con);
				break;
			}else {
				System.out.println("invalid currency code thanks");
				
			}
		}
		in.close();
	}
}
