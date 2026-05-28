package mar23assignment;

public class tripplanner {
	static void check(String dest , int budget)
	{
		if(dest == "vizag")
		{
			if(budget == 1000)
			{
				System.out.println("choose bus");
			}
			if(budget == 3000)
			{
				System.out.println("choose car");
			}
		}
		if(dest == "hyderabad")
		{
			if(budget == 2000)
			{
				System.out.println("choose train");
			}
			if(budget == 6000)
			{
				System.out.println("choose flight");
			}
			if(budget == 3500)
			{
				System.out.println("choose bus");
			}
		}
	}

	public static void main(String[] args) {
		check("vizag",1000);
		check("vizag",3000);
		check("hyderabad",2000);
		check("hyderabad",3500);
		check("hyderabad", 6000);

	}

}
