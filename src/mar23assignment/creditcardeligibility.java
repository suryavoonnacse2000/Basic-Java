package mar23assignment;

public class creditcardeligibility {
	static int sal = 40000;
	static int age = 18;
	static void check(int a, int b)
	{
		if(a<age)
		{
			System.out.println("you are of low age");
		}
			else if(b<=sal)
				{
					System.out.println("your income is too low for a credit card " );
				}
			
	}

	public static void main(String[] args) {
		
		check(15,42000);
		check(18,4000);
		check(20, 45000);
		check(14,30000);
		
	}

}
