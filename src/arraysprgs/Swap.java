package arraysprgs;

public class Swap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1,24,5,6,53,65,75,45};
		for(int num : arr) {
			System.out.print(num + " ");
		}
		System.out.println();
		swap(arr,2,6);
		for(int num : arr) {
			System.out.print(num + " ");
		}
	}
	
	static void swap(int[] ar, int index1, int index2) {
		int temp = ar[index1];
		ar[index1] = ar[index2];
		ar[index2] = temp;
	
	}

}
