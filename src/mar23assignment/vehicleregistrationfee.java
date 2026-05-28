package mar23assignment;

public class vehicleregistrationfee {
	static void check(String type, String emission)
	{
		if(type == "car")
		{
			if(emission == "high")
			{
				System.out.println("registrayion fee : 500 ");
			}
			if(emission == "clean")
			{
				System.out.println("registrayion fee : 200 ");
			}
		}
		if(type == "truck")
		{
			if(emission == "high")
			{
				System.out.println("registrayion fee : 1500 ");
			}
			if(emission == "clean")
			{
				System.out.println("registrayion fee : 1200 ");
			}
		}
	}

	public static void main(String[] args) {
		check("car","high");
		check("car","clean");
		check("truck","high");
		check("truck","clean");
		
		

	}

}
