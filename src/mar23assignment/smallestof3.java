package mar23assignment;

public class smallestof3 {
	static void small(int a, int b, int c)
	{
		if(a<b && a<c)
		{
				System.out.println(a);
		}
		if(b<a && b<c)
		{
				System.out.println(b);
		}
		if(b>c && c<a)
		{
			System.out.println(c);
		}
	}

	public static void main(String[] args) {
		small(2,4,5);
		small(2,0,4);
		small(6,4,3);

	}

}
