package methods;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(isArmstrong(153));
		reference();
		}
		
	
	
	static boolean isArmstrong(int n) { 
		
		int org = n;
		int sum = 0;
		
		while (n > 0) {
			int rem = n % 10;
			n = n / 10;
			sum = sum + rem*rem*rem;
		}
		return sum == org;
	}
	
	static void reference() {
		System.out.println("these are armstrong number below 1000");
		for (int i = 1; i < 10000; i++) {
			if(isArmstrong(i)) {
				System.out.print(i + " ");
			}
	    }
	}
	
	
	
}
