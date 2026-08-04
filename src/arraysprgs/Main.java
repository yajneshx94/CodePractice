package arraysprgs;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// array syntax 
		//int[] array_name = new int[size];
		int[] arr = new int[5];
		arr[0] = 23;
		arr[1] = 46;
		arr[2] = 72;
		arr[3] = 91;
		arr[4] = 23;
//		arr[5] = 85;
		System.out.println(Arrays.toString(arr));
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	
	}

}
