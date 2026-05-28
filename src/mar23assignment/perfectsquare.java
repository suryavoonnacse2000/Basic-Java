package mar23assignment;

public class perfectsquare {
	static void check(int a)
	{
		double x = Math.sqrt(a);
		int y = (int)x;
		if(y*y == a)
		{
			System.out.println(a+ " is a perfect sqaure");
		}
		else
		{
			System.out.println(a+ " is not a perfect square");
		}
		
	}
	public static void main(String[] args)
	{
		check(49);
		check(64);
		check(24);
		
	}

}
