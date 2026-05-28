package mar23assignment;

public class voteeligibilityandcountry {
	static void agecheck(int age,  String country)
	{
		if(age >= 16 && country == "india")
		{
			System.out.println("person is eligible for voting");
		}
		else
		{
			System.out.println("person is not eligible for voting ");
		}
	}

	public static void main(String[] args) {
		agecheck(15,"nigeria");
		agecheck(17,"india");
		agecheck(15,"india");
		agecheck(17, "nigeria");
		

	}

}
