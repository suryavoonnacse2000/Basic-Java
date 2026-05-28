package exam2;

public class question7 {
	static int getNumber()
	{
		return (int)(Math.random()*100)+1;
	}

	public static void main(String[] args) {
		System.out.println(getNumber());
	}

}
