package mar23assignment;

public class prime {

	public static void main(String[] args) {
		int n = 10;
		int c = 0;
		if(n==1 || n==0)
		{
			System.out.println("given number " +n+ " is neither prime nor composite number ");
		}
		else
		{
			for(int i=2; i<=n-1; i++)
			{
				if(n%i==0)
				{
					c++;
				}
			}
			if (c == 0)
			{
				System.out.println("given number "+n+" is prime number");
			
			}
			if(c!=0)
			{
				System.out.println("given number " +n+" is not prime");
			}
		}

	}

}
