package basics;

// import java.util.Scanner;

public class Loops {

	public static void main(String[] args) {
		
	//	for (int i = 1; i <= 10; i += 2) {
	//		System.out.println("Even times the loop ran.. " + i);
	//	}

		// to print numbers from 1 to n
	/*	Scanner in = new Scanner(System.in);
		System.out.print("Enter the number u want to end with : ");
		int n = in.nextInt();
		if(n == 0) {
			System.out.println("Please enter a NATURAL NUMBER !");
		} else {
		for (int i = 1; i <= n ; i++) {
			System.out.println(i);
		}
	  }	*/
	
	/*	int num = 1;
		while (num <= 5) {
			System.out.println(num);
			num+=1;
		}
	*/
		int n = 1;
		do {
			System.out.println(n);
		} while(n <= 0); // IRRESPECTIVE OF THE CONDITION GETS FAILED AT FIRST TRY YET IT RUNS ATLEAST 1 TIME
	
	}

}
