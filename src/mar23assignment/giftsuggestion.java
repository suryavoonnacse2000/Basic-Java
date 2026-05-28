package mar23assignment;

public class giftsuggestion {
	static void check(String recipent, String occasion)
	{
		if(recipent == "male")
		{
			if(occasion == "anniversary")
			{
				System.out.println("gift is watch ");
			}
			if(occasion == "birthday")
			{
				System.out.println("gift is shirt  ");
			}
			if(occasion == "persnol")
			{
				System.out.println("gift is books ");
			}
		}
		if(recipent == "female")
		{
			if(occasion == "anniversary")
			{
				System.out.println("gift is jewellary  ");
			}
			if(occasion == "birthday")
			{
				System.out.println("gift is perfume  ");
			}
			if(occasion == "persnol")
			{
				System.out.println("gift is flowers ");
			}
		}
	}

	public static void main(String[] args) {
		check("male","anniversary");
		check("male","birthday");
		check("male","persnol");
		check("female","anniversary");
		check("female","birthday");
		check("female","persnol");
		
		
		

	}

}
