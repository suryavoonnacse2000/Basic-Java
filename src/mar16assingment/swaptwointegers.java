package mar16assingment;

public class swaptwointegers {

	public static void main(String[] args) {
		int a = 10;
		int b = 5;
		System.out.println("a value before swap is" +a );
		System.out.println("a value before swap is" +b );
		a = a+b;
		b = a-b;
		a = a-b;
		System.out.println("a value after swap is" +a );
		System.out.println("b value after swap is" +b );
		
	}

}
