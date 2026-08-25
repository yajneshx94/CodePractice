package binarySearch;
// works with sorted array either ascending or descending 
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1,2,3,4,5,6,7,8,9};
		int target = 4;
		System.out.println(binarysearch(arr,target));

	}
	
	static int binarysearch(int[] ar, int target) {
		int start = 0;
		int end = ar.length - 1;
		
		while(start<=end) {
			int mid = start + (end - start)/2;
			if(ar[mid]>target) {
				end = mid -1;
			}else if(ar[mid]<target) {
				start = mid + 1;
			}else {
				return mid;
			}
		}
		return -1;
	}

}
