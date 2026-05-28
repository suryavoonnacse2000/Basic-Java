package mar23assignment;

public class greaterusingnestedif {

	public static void main(String[] args) {
		int x = 15;
		int y = 8;
		if(x>y)
		{
			if(x>20)
			{
				System.out.println(x+ " is greater than both y and 20");
			}
			else
			{
				System.out.println(x+" is greater than y but not greater than 20");
			}
		}
		else
		{
			System.out.println(x+ "is lower than both y ans 20 ");
		}
	}

}
