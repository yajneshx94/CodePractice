package excercise;

import java.util.Scanner;

public class GreetingName {

	public static void main(String[] args) {


		Scanner in = new Scanner(System.in); // accepts string from the keyboard
		System.out.print("Enter your name ...?  ");
		String n = in.next();
		System.out.println("Hey!, It's nice to have you here " + n);
in.close();
	}

}
