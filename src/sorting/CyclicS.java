package sorting;

public class CyclicS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1,2,0};
		System.out.println(sort(arr));

	}
	
	static int sort(int[] nums) {
		int i = 0;
		while(i < nums.length) {
			int correct = nums[i]-1;
			if(nums[i] > 0 && nums[i] <= nums.length && nums[i] != nums[correct]) { // using arr[i] > 0 to ignore 0 to negative numbers .
				                                                // coz eventually they ll give negative indices which
				                                                // results in ArrayIndexOutOfBounds
				swap(nums,i,correct);
			}else {
				i++;
			}
		}
	  
		// find missing [0,1,2] len = 3
		for(int index = 0; index < nums.length ; index++) {
			if(nums[index]!=index+1) {  
				/*
				 * In the final scan, don’t ignore negatives or zeros.
				 * Any mismatch (arr[index] != index + 1) gives the first missing positive.
				 * Only ignore non-positives during cyclic sort to avoid index errors.
				 */                            
				return index+1;
			}
		}
		return nums.length+1;
	}
	
	static void swap(int[] arr, int a, int b) {
		int temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;
	}

}
