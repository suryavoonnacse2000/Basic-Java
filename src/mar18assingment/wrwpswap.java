package mar18assingment;

public class wrwpswap {
	static int swap(int a, int b)
	{
		int c = b;
		b = a;
		a = c;
		
		System.out.println("after swap a is " +a);
		System.out.println("after swap b is " +b);
		return c;
	}

	public static void main(String[] args) {
		swap(5,6);

	}

}
