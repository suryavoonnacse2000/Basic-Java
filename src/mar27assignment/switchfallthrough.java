package mar27assignment;

public class switchfallthrough {

	public static void main(String[] args) {
		String animal = "tiger";
		char a = 'a';
		if(animal == "dog")
		{
			
			a = 'g';
		}
		else if(animal == "cat")
		{
			
			a = 'c';
		}
		else if(animal == "tiger")
		{
			
			a = 'l';
		}
		switch(a)
		{
		case 'g':
			System.out.println("barking");
			break;
		case 'c':
			System.out.println("drinking milk");
			break;
		case 'l':
			System.out.println("fighting");
			
		default :
			System.out.println("no animal");
			break;
			
		}
	}

}
