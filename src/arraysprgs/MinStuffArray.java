package arraysprgs;

public class MinStuffArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//	int[] arr = null;
    	int[] arr = {94,23,21,35,34,2642,7543,341,13,43};
		int ans = min(arr);
		System.out.println(ans);

	}
	
	static int min(int[] ar) {
		if(ar == null || ar.length == 0) {
			return -1;
		}
		int ele = ar[0];
		for (int i = 0; i < ar.length; i++) {
			if(ele > ar[i]) {
				ele = ar[i];
			}
		}
		return ele;
	}

	
}
