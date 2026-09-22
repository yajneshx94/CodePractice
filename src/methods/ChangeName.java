package methods;

public class ChangeName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//	String name = "Levi";
		
	//	Change(name);
	//	System.out.println("outside function " + name);
		
		{
			int c = 100;
					System.out.println(c); //scope 
		}
	
          int c = 1000;  // scope
          System.out.println(c);

	}
	
	static void Change(String naam){
		System.out.println(naam);
		naam = "eren";
		System.out.println(naam);
		
	}

}
