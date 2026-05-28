package mar23assignment;

public class studyplanner {
	static void check(String subject1, String subject2)
	{
		if(subject1 == "maths-high " && subject2 == "english-low")
		{
			System.out.println("maths first and english next ");
		}
		if(subject1 == "english-high " && subject2 == "maths-low" )
		{
			System.out.println("english first and maths next ");
		}
	}

	public static void main(String[] args) {
		check("maths-high ","english-low");
		check("english-high ","maths-low");
		
		
		
		

	}

}
