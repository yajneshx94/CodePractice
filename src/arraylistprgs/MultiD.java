package arraylistprgs;

import java.util.ArrayList;
import java.util.Scanner;

public class MultiD {

	public static void main(String[] args) {
		// 2-D ArrayList 
		Scanner in = new Scanner(System.in);
		ArrayList <ArrayList<Integer>> matrix = new ArrayList<>();
		int row = 3;
		int col = 3;
		for (int i = 0; i < row; i++) {      // this will initialize the arraylist 
			matrix.add(new ArrayList<>());	
		}
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print("enter element: ");
				matrix.get(i).add(in.nextInt());  
			}
		}
		
		System.out.println(matrix);
		in.close();

	}

}
