package mar23assignment;

public class evenodddivi5 {
	static void check(int a)
	{
		if(a%2==0)
		{
			System.out.println("number is even");
			if(a%5==0)
			{
				System.out.println("number is even and divisible by 5");
			}
		}
		else
		{
			System.out.println("number is odd");
		}
	}

	public static void main(String[] args) {
		check(6);
		check(7);
		check(30);

	}

}
