package methods;

public class overloading {
	public static void main(String[] args) {
		//Levi made this
	//	greet("levi");
	//	greet(2,3);
		int f1 = sum(2,3);
		int f2 = sum(3,4,5);
		System.out.println(f1);
		System.out.println(f2);
	}
	
	static void greet(String hello) {
		System.out.println("Hi, Hello How are you? " + hello);
		System.out.println("first function \n");
	}
	
	static void greet(int a,int b) {
		System.out.println(b +" hell, nahh bruh this is goofyy " + a);
		System.out.println("second function ");
	}
	
	static int sum(int a, int b) {
		return a + b;
	}
	
	static int sum(int a, int b, int c) {
		return a + b + c;
	}
	
}
