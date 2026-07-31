package arraylistprgs;

import java.util.ArrayList;
import java.util.Collections;



public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> sike = new ArrayList<>(10);
		sike.add(10);
		sike.add(18);
		sike.add(16);
		sike.add(17);
		sike.add(15);
		sike.add(14);
		sike.add(10);
		sike.add(13);
		sike.add(12);
		sike.add(19);
		sike.add(10);
		sike.add(18);
		sike.add(16);
		sike.add(17);
		sike.add(15);
		sike.add(14);
		sike.add(10);
		sike.add(13);
		sike.add(12);
		int size = sike.size();
		System.out.println(size);
		sike.remove(1); // removes element by the index specified
		for(int dawg : sike) {
			System.out.print(dawg + " ");
		}
		System.out.println();
		sike.remove(Integer.valueOf(10)); // removes the element at the first occurrence 
		for(int dawg : sike) {
			System.out.print(dawg + " ");
		}
		System.out.println();
		sike.remove(Integer.valueOf(10));
		for(int dawg : sike) {
			System.out.print(dawg + " ");
		}
		System.out.println();
		System.out.println("size " + sike.size());
		boolean has = sike.contains(18);  // checks whether the element is present in the arraylist returns true for yes and false for no
		System.out.println(has);
		for(int num : sike) {        // this is an for-each loop that int num is a temp variable just store a element at the moment of iteration and follow the command inside the body
			System.out.print(num + " ");
		}
		int x = sike.get(0);
		System.out.println("\n get stuff ---> " + x); 
		Collections.sort(sike); // sorts in ascending order
		for(int ele : sike ) {
			System.out.print(ele + " ");
		}
		System.out.println();
		Collections.reverse(sike);
		for(int dawg : sike) {
			System.out.print(dawg + " ");
		}
		Collections.sort(sike);
		int i = Collections.binarySearch(sike,19);
		System.out.println("result --> "+i);

	}

}
