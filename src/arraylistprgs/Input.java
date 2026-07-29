package arraylistprgs;

import java.util.ArrayList;
import java.util.Scanner;

public class Input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		ArrayList<Integer> xi = new ArrayList<>(10);
		for (int i = 0; i < 10; i++) {
			xi.add(in.nextInt());
		}
		for (int num : xi) {
			System.out.print(num + " ");
		}
		
		in.close();

	}

}
