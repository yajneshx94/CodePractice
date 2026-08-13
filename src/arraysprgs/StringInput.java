package arraysprgs;

import java.util.Arrays;
import java.util.Scanner;

public class StringInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		String[] ring = {"ping","pong","jing","jong"};
		String[] str = new String[4];
		for (int i = 0; i < str.length; i++) {
			str[i] = in.next();
		}
		System.out.println(Arrays.toString(str));
		for (int i = 0; i < str.length; i++) {
			System.out.println(ring[i]);
		}
	//	for (int i = 0; i < str.length; i++) {
	//		System.out.println(str[i]);
			
	//	}
in.close();
	}

}
