package mar23assignment;

public class multiplesof2and3 {
	static void check(int a)
	{
		if(a%2==0 && a%3==0)
		{
			System.out.println("given number is multiple of 2 and 3");
		}
		else
		{
			System.out.println("given number is not a multiple of 2 and 3");
		}
	}

	public static void main(String[] args) {
		check(5);
		check(6);
		

	}

}
