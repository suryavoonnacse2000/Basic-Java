package mar23assignment;

public class voteeligibility {
	void agecheck(int age)
	{
		if(age >= 18)
		{
			System.out.println("person is eligible for voting");
		}
		else
		{
			System.out.println("person is not eligible for voting ");
		}
	}

	public static void main(String[] args) {
		voteeligibility check = new voteeligibility();
		check.agecheck(15);
		check.agecheck(18);
		check.agecheck(25);
		
	}

}
