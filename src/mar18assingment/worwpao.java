package mar18assingment;

public class worwpao {
	static void surya()
	{
		System.out.println("hiii this is surya");
	}
	void add(int a, int b)
	{
		int c = a+b;
		int d = a-b;
		int e = a*b;
		int f = a/b;
		System.out.println("addition of a and b is "+c);
		System.out.println("substraction of a and b is"+d);
		System.out.println("multiplication of a and b is" +e);
		System.out.println("division of a and b is" +f);
		
		surya();
	}

	public static void main(String[] args) {
		worwpao s4 = new worwpao();
		s4.add(6, 5);
	}

}
