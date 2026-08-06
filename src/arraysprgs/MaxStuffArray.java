package arraysprgs;

public class MaxStuffArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = null;
     	int[] arr1 = {18,34,24,12,543,64,75,16,96};
        int ans = max(arr);
        System.out.println(ans);
        System.out.println(max(arr1));
	}
	
	static int max(int[] ar) {
		if(ar == null || ar.length == 0) {
			return -1; // returns -1 if the array is null or it's length is zero
		}
		int maxele = ar[0];
		for (int i = 0; i < ar.length; i++) {
			if(ar[i] > maxele) {
				maxele = ar[i];
			}
		}
		return maxele;
	}

}
