package mar23assignment;

public class vowelconsonantspecial {
	static void check(char a)
	{
		if((a>='a' && a<='z') || (a>='A' && a<='Z'))
		{
			if((a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u') || (a == 'A' || a == 'E' || a == 'I' || a == 'O' || a == 'U'))
			{
				System.out.println(" given char:"+ a +" is vowel ");
			}
			else
			{
				System.out.println( " gievn char: "+ a + " is consonant ");
			}
			
			
			//System.out.println("given char "+ a +" is a letter");
		}
		else 
		{
			System.out.println("given character "+ a +" is neither vowel nor consonant ");
		}
	}

	public static void main(String[] args) {
		check('a');
		check('A');
		check('g');
		check('G');
		check('>');

	}

}
