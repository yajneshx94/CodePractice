package excercise;

import java.util.Scanner;

public class FruitChecker {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.print("Enter a fruit : ");
		String fruits = in.next().trim();
		System.out.print("Enter a juice : ");
		String juice = in.next().trim();
		// SWITCH CASE EXAMPLE ;-)
		switch (fruits){
		
		case "apple":
			System.out.println("a red magical fruit");
			// NESTED SWITCH CASE
			switch (juice) {
			case "wine":
				System.out.println("fermenting the apple");
				break;
			case "milkshake":
				System.out.println("grind with milk and ice-cream");
				break;
			case "crushed":
				System.out.println("making apple to drip juice");
				break;
			default:
				System.out.println("enter a valid input ");
			}
			break;
		case "mango":
			System.out.println("Most preffered fruit");
			switch (juice) {
			case "wine":
				System.out.println("fermenting the mangi");
				break;
			case "milkshake":
				System.out.println("grind with milk and ice-cream");
				break;
			case "crushed":
				System.out.println("making mango to drip juice");
				break;
			default:
				System.out.println("enter a valid input ");
			}
			break;
		case "banana":
			System.out.println("Excellent for Pie's");
			switch (juice) {
			case "wine":
				System.out.println("fermenting the banana");
				break;
			case "milkshake":
				System.out.println("grind with milk and ice-cream");
				break;
			case "crushed":
				System.out.println("making apple to drip juice");
				break;
			default:
				System.out.println("enter a valid input ");
			}
			break;
		case "grapes":
			System.out.println("tine tiny fruits");
			break;
		default:
			System.out.println("Please enter a valid fruit");
		} 
		
	/*	System.out.print("enter the a day (number) : ");
		int day = in.nextInt();
		
		switch(day) {
		
		case 1 -> System.out.println("Sunday");
		case 2 -> System.out.println("Monday :[");
		case 3 -> System.out.println("Tuesday :|");
		case 4 -> System.out.println("Wednesday :(");
		case 5 -> System.out.println("Thrusday :)");
		case 6 -> System.out.println("Friday !");
		case 7 -> System.out.println("Saturday !");
		default -> System.out.println("USE 1 to 7");
		
		}
		*/
in.close();
	}

}
