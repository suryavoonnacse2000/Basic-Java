package mar23assignment;

public class absolutevalue {
	static void check(int a)
	{
		if (a<0)
		{
			int b = a+(2*-a);
			System.out.println("absolute value of "+ a +" is "+b);
		}
		else
		{
			System.out.println("absolute value of "+ a + " is " +a);
		}
	}

	public static void main(String[] args) {
		check(54);
		check(-72);
		check(-102);
		check(15);
	}

}
