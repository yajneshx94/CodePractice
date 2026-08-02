package arraysprgs;

import java.util.Arrays;
import java.util.Scanner;

public class Input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		int[] arr ;
		arr = new int[5];
		for (int i = 0; i <= arr.length-1; i++) {
			System.out.print("Enter an element : ");
			arr[i] = in.nextInt();
		}
		
		System.out.println(Arrays.toString(arr));
		
in.close();
	}

}
