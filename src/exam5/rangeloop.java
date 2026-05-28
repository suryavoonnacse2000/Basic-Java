package exam5;

public class rangeloop {
	static char z ;

	public static void main(String[] args) {
		int a =110;
		
		for(int k = 0;k<=100;k++)
		{
			if(k==a)
			{
				z ='y';
			}
		}
		if(z=='y')
		{
			System.out.println("number found");
		}
		else
		{
			System.out.println("INVALID INPUT");
		}

	}

}
