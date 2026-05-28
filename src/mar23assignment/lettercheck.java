package mar23assignment;

public class lettercheck {
	static void lettercheck1(char a)
	{
		if((a>='a' && a<='z') || (a>='A' && a<='Z'))
		{
			System.out.println("given char "+ a +" is a letter");
		}
		else
		{
			System.out.println("given character "+ a +" is not letter");
		}
	}

	public static void main(String[] args) {
		lettercheck1('z');
		lettercheck1('a');
		lettercheck1('A');
		lettercheck1('Z');
		lettercheck1('g');
		lettercheck1('H');
		lettercheck1('<');
		
		
	}

}
