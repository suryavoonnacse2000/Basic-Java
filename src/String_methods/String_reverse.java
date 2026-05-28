package String_methods;

public class String_reverse {

	public static void main(String[] args) {
		String s ="india is my country";
		String[] w= s.split(" ");
		for(int i=0;i<w.length;i++)
		{
			String w1 = w[i];
			for(int j=w1.length()-1;j>=0;j--)
			{
				System.out.print(w1.charAt(j));
			}
			System.out.print(" ");		
		}

	}

}
