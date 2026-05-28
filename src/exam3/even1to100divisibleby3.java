package exam3;

public class even1to100divisibleby3 {

	public static void main(String[] args) {
		for(int a =1; a<=100; a++)
		{
			if(a%2==0)
			{
				if(a%3==0)
				{
					System.out.println(a);
				}
			}
		}
	}

}
