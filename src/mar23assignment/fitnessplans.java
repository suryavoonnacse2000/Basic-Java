package mar23assignment;

public class fitnessplans {
	static void check(String level, String goal)
	{
		if(level == "beginner")
		{
			if(goal == "weight loss")
			{
				System.out.println("plan time is 6 months  ");
			}
			if(goal == "muscle gain")
			{
				System.out.println("plan time is 4 months  ");
			}
			if(goal == "overall fitness")
			{
				System.out.println("plan time is 10 months  ");
			}
		}
		if(level == "intermediate")
		{
			if(goal == "weight loss")
			{
				System.out.println("plan time is 4 months  ");
			}
			if(goal == "muscle gain")
			{
				System.out.println("plan time is 3 months  ");
			}
			if(goal == "overall fitness")
			{
				System.out.println("plan time is 6 months  ");
			}
		}
		if(level == "advanced")
		{
			if(goal == "weight loss")
			{
				System.out.println("plan time is 3 months  ");
			}
			if(goal == "muscle gain")
			{
				System.out.println("plan time is 2 months  ");
			}
			if(goal == "overall fitness")
			{
				System.out.println("plan time is 3 months  ");
			}
		}
		
		
	}

	public static void main(String[] args) {
		check("beginner","weight loss");
		check("intermediate","muscle gain");
		check("advanced","overall fitness");
		check("beginner","muscle gain");
		check("intermediate","weight loss");
		check("advanced","weight loss");
		check("beginner","overall fitness");
		check("intermediate","overall fitness");
		check("advanced","muscle gain");
		
		

	}

}
