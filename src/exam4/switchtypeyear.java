package exam4;

public class switchtypeyear {

	public static void main(String[] args) {
		int year = 1601;
		char a = 'a';
		if(year%4 == 0)
		{
			
			a = 'l';
		}
		else
		{
			a = 'p';
		}
		switch(a)
		{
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
