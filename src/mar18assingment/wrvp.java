package mar18assingment;

public class wrvp {
	static int sum(int...numbers)
	{
		int total  = 0;
		for (int n:numbers)
		{
			total += n;
		}
		return total;
	}

	public static void main(String[] args) {
		System.out.println(sum(10,20));
		System.out.println(sum(1,2,3,4,5));
		System.out.println(sum(100));
	}

}
