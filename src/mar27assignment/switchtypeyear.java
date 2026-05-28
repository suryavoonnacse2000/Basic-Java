package mar27assignment;

public class switchtypeyear {

	public static void main(String[] args) {
		int year = 1600;
		char a = 'a';
		if(year%400 == 0)
		{
			
			a = 'g';
		}
		else if(year%100 == 0)
		{
			
			a = 'c';
		}
		else if(year%4 == 0)
		{
			
			a = 'l';
		}
		else
		{
			a = 'p';
		}
		switch(a)
		{
		case 'g':
			System.out.println("gregorian leap year");
			break;
		case 'c':
			System.out.println("common year");
			break;
		case 'l':
			System.out.println("leap year");
			break;
		case 'p':
			System.out.println("common year");
			break;
		default :
			System.out.println("no year");
			break;
			
		}
	}

}
