package exam5;

public class switchtypeyear {

	public static void main(String[] args) {
		int year = 1600;
		
		if(year%400 == 0)
		{
			
			System.out.println("gregorian leap year");
		}
		else if(year%100 == 0)
		{
			
			System.out.println("common year");
		}
		else if(year%4 == 0)
		{
			
			System.out.println("leap year");
		}
		else
		{
			System.out.println("common year");
		}
		
	}

}
