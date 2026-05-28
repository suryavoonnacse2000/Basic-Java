package mar23assignment;

public class largestnumber {
	static void larger(int a, int b)
	{
		if(a>b)
		{
			System.out.println(a+" is larger in among the two numbers");
		}
		else
		{
			System.out.println(b+ " is larger number among two numbers");
		}
	}

	public static void main(String[] args) {
		larger(15,26);
		larger(90,56);

	}

}
