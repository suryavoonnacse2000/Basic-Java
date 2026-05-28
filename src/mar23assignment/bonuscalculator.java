package mar23assignment;

public class bonuscalculator {
	static void bonus(String performance, int years)
	{
		if(performance == "good")
		{
			if(years >= 0 && years <=2 )
			{
				System.out.println("bonus amount is : 1000");
			}
			if(years >= 3 && years <=4 )
			{
				System.out.println("bonus amount is : 2000");
			}
			if(years >= 5  )
			{
				System.out.println("bonus amount is : 3000");
			}
		}
		if(performance == "average")
		{
			if(years >= 0 && years <=2 )
			{
				System.out.println("bonus amount is : 2000");
			}
			if(years >= 3 && years <=4 )
			{
				System.out.println("bonus amount is : 3000");
			}
			if(years >= 5  )
			{
				System.out.println("bonus amount is : 4000");
			}
		}
		if(performance == "excellent")
		{
			if(years >= 0 && years <=2 )
			{
				System.out.println("bonus amount is : 3000");
			}
			if(years >= 3 && years <=4 )
			{
				System.out.println("bonus amount is : 4000");
			}
			if(years >= 5  )
			{
				System.out.println("bonus amount is : 5000");
			}
		}
	}

	public static void main(String[] args) {
		bonus("good",2);
		bonus("good",3);
		bonus("good",6);
		bonus("average",2);
		bonus("average",3);
		bonus("average",6);
		bonus("excellent",2);
		bonus("excellent",3);
		bonus("excellent",6);

	}

}
