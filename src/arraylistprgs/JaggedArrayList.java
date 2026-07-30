package arraylistprgs;

import java.util.Scanner;
import java.util.ArrayList;

public class JaggedArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		ArrayList<ArrayList<Integer>> jaggedList = new ArrayList<>();
		
		System.out.print("Enter the number of rows :");
		int numrow = in.nextInt();
		for (int i = 0; i < numrow; i++) {
			System.out.print("Enter the number of element in row " + i + ": ");
			int col = in.nextInt();
			ArrayList <Integer> row = new ArrayList<>();
			for (int j = 0; j < col; j++) {
				System.out.print("Enter the element ["+i+"]["+j+"] : ");
				row.add(in.nextInt());
			}
		jaggedList.add(row);
		}
		
		System.out.println("\n\t JAGGED ARRAYLIST \n");
		for (int i = 0; i < numrow; i++) {
			System.out.println("row"+i+": "+jaggedList.get(i)); // gets a element in that index . in this case those each elements are arraylist itself
			System.out.println("iteration " + i);
		}
		in.close();
	}
}
