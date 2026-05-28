package exam4;

public class biggestof3 {
	void biggest(int a, int b, int c)
	{
		if(a>b && a>c)
		{
			System.out.println("a is big ");
		}
		if(b>a && b>c)
		{
			System.out.println("b is big ");
		}
		if(c>b && c>a)
		{
			System.out.println("c is big ");
		}
	}
			

	public static void main(String[] args) {
		biggestof3 b = new biggestof3();
		b.biggest(5, 8, 4);
	}

}
