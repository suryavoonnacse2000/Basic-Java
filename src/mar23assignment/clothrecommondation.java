package mar23assignment;

public class clothrecommondation {
	static void check(int temp, boolean weather)
	{
		if(weather == true)
		{
			if(temp<=26 && temp >=18)
			{
				System.out.println("use sweater");
			}
			if(temp<18 && temp>=0)
			{
				System.out.println("use blanket+sweater");
			}
			if(temp >= 27)
			{
				System.out.println("not need of any ");
			}
			
		}
		if(weather == false)
		{
			if(temp<=26 && temp >=18)
			{
				System.out.println("use sweater");
			}
			if(temp<18 && temp>=0)
			{
				System.out.println("use blanket+sweater");
			}
			if(temp >= 27)
			{
				System.out.println("not need of any ");
			}
			
		}
	}

	public static void main(String[] args) {
		check(15,true);
		check(20,true);
		check(28,true);
		check(15,false);
		check(20,false);
		check(28,false);
		

	}

}
