package linearSearch;
// works with unsorted array 
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {42,53,90,84,36,23,52,32,34,43};
		int target = 32;
		System.out.println(linearSearch(arr,target));

	}
	
	static int linearSearch(int[] arr, int target) {
		for (int i = 0; i < arr.length; i++) {
			if(arr[i] == target) {
				return i;
			}
		}
		return -1;
	}

}
