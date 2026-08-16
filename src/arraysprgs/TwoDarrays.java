package arraysprgs;

import java.util.Scanner;

public class TwoDarrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * to print something like this 
		 * 1 2 3
		 * 4 5 6 
		 * 7 8 9
		 * a 2 diminsional array with row and column
		 */
		Scanner in = new Scanner(System.in);
		int[][] joke = new int[3][3];  // here i can  save 3 row and no limit for col 
	//	int[][] joke2 = { {1,3,4},    // a pre defined 2d array
	//			{2,3,4},{6,7,8}};
		
	/*	for (int i = 0; i < joke2.length; i++) {
			for (int j = 0; j < joke2[i].length; j++) {
				System.out.print(joke2[i][j] + " ");	
			}
			System.out.println();
		}	*/
		
	for (int i = 0; i < 3; i++) {
		for (int j = 0; j < 3; j++) {
		    joke[i][j] = in.nextInt();
	
		}
	}	
	for (int i = 0; i < 3; i++) {
		for (int j = 0; j < 3; j++) {
		    System.out.print(joke[i][j] + " ");
		}
		System.out.println(); 
		
	}
	in.close();
}


}


