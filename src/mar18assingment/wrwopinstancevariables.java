package mar18assingment;

public class wrwopinstancevariables {
	int g = 110;
	int add()
	{
		int a = 10;
		int b = 15;
		int c = a+b;
		return c;
	}

	public static void main(String[] args) {
		wrwopinstancevariables s2  = new wrwopinstancevariables();
		System.out.println(s2.add());
		System.out.println(s2.add()+s2.g);

	}

}
