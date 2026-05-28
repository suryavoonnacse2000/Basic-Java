package mar27assignment;

public class switchtypesofseason {

	public static void main(String[] args) {
		int sides = 5;
		char a = 'a';
		if(sides == 3)
		{
			
			a = 'g';
		}
		else if(sides == 4)
		{
			
			a = 'c';
		}
		else if(sides == 5)
		{
			
			a = 'l';
		}
		switch(a)
		{
		case 'g':
			System.out.println("triangle");
			break;
		case 'c':
			System.out.println("quadralateral");
			break;
		case 'l':
			System.out.println("pentagon");
			break;
		default :
			System.out.println("no sides ");
			break;
			
		}
	}

}
