package mar23assignment;

public class evenodd {
	static void checknumber(int a)
	{
		if(a%2 == 0)
		{
			System.out.println(a+" is even number");
		}
		else
		{
			System.out.println(a+" is odd number ");
		}
	}

	public static void main(String[] args) {
		checknumber(2);
		checknumber(5);
		

	}

}
