package mar27assignment;

public class numberofconsonants {

	public static void main(String[] args) {
		String abc = "vcube software solutions";
		int l = abc.length();
		int h = 0;
		for(int i=0;i<l;i++)
		{
			char c = abc.charAt(i);
			if((c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') || (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U' || c == ' '))
			{
				//System.out.println(c);
			}
			else
			{
				h++;
			}

		}
		System.out.println(h);

	}

}
