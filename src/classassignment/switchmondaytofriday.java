package classassignment;

public class switchmondaytofriday {

	public static void main(String[] args) {
		int a = 10;
		int b = 15;
		char c = 'S';
		switch(c)
		{
			case  'A' : System.out.println("ADDITION of two numbers is: "+(a+b));
			break;
			case  'D' : System.out.println("DIVISION of two numbers is: "+(a/b));
			break;
			case  'M' : System.out.println("MULTIPLICATION of two numbers is: "+(a*b));
			break;
			case  'S' : System.out.println("DIVISION	 of two numbers is: "+(a-b));
			break;
			default : System.out.println("invalid operator code");
			break;

			
			
		}
	}

}
