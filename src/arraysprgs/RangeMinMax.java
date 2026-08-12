package arraysprgs;



public class RangeMinMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {23,45,54,74,12,64,86,46,97,78,24,14,9,2};
		System.out.println(rangeMax(arr,3,8));
		System.out.println(rangeMin(arr,3,8));

	}
	
	static int rangeMax(int[] ar, int start, int end) {
		int max = ar[start];
		for (int i = start; i <= end; i++) { // < does not include end <= include end
			if(max < ar[i]) {
				max = ar[i];
			}	
		}
		return max;
	}
	
	static int rangeMin(int[] ar, int start, int end) {
		int min = ar[0];
		for (int i = start; i <= end; i++) { // < does not include end <= include end
			if(ar[i] < min) {
				min = ar[i];
			}
		}
		return min;
	}

}
