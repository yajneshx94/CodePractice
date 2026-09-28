package methods;

import java.util.Scanner;

public class Swap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*	int a = 10;
		int b = 30;
		
		System.out.println("a was "+ a + "\nb was " + b);

		// we ll use temp
		
		int temp = a;
		a = b;
		b = temp;
		
		System.out.println("a = "+ a + "\nb = " + b);
*/
		Scanner in = new Scanner(System.in);
		System.out.print("Enter A : ");
		int a = in.nextInt();
		System.out.print("Enter B : ");
		int b = in.nextInt();
		
		swap(a,b);
		in.close();
	} 
	
	static int swap(int a, int b) {
		int temp = a;
		a = b;
		b = temp;
		System.out.println("a = " + a + "\n" + "b = " + b);
		return 0;
	}

}
