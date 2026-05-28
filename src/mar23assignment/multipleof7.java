package mar23assignment;

public class multipleof7 {
	static void check(int a)
	{
		if(a%7 == 0)
		{
			System.out.println(a+" is multiple of 7");
		}
		else
		{
			System.out.println(a+" is not multiple of 7");
		}
	}

	public static void main(String[] args) {
		check(21);
		check(15);
	

	}

}
