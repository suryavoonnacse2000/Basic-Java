package mar23assignment;

public class ticketprice {
	static void check(int age, int height )
	{
		if(age < 10)
		{
			if(height < 3)
			{
				System.out.println("$8");
			}
			else
			{
				System.out.println("$12");
			}
		}
		else if(age > 10)
		{
			if(height >3)
			{
				System.out.println("$18");
			}
			else 
			{
				System.out.println("under height ");
			}
		}
		
	}

	public static void main(String[] args) {
		check(9,2);
		check(11,2);
		check(13,4);
		check(13,2);
	}

}
