package mar18assingment;

public class wrwopstaticvariables {
	static int d =15;
	int add()
	{
		int a = 10;
		int b = 15;
		int c = a+b+d;
		return c;
	}

	public static void main(String[] args) {
		wrwopstaticvariables s2  = new wrwopstaticvariables();
		System.out.println(s2.add());

	}

}
