package mar23assignment;

public class deliverycharges {
	static void check(float distance, float orderamount )
	{
		if(distance >=0 && distance <=3)
		{
			if(orderamount>=0 && orderamount <=200)
			{
				System.out.println("deliver charges are 60");
			}
			if(orderamount>=201 && orderamount <=400)
			{
				System.out.println("deliver charges are 30");
			}
			if(orderamount>=401 && orderamount <=600)
			{
				System.out.println("deliver charges are 10");
			}
			if(orderamount>=600)
			{
				System.out.println("deliver charges are 0");
			}
		}
		if(distance >=3.1 && distance <=6)
		{
			if(orderamount>=0 && orderamount <=200)
			{
				System.out.println("deliver charges are 70");
			}
			if(orderamount>=201 && orderamount <=400)
			{
				System.out.println("deliver charges are 40");
			}
			if(orderamount>=401 && orderamount <=600)
			{
				System.out.println("deliver charges are 20");
			}
			if(orderamount>=600)
			{
				System.out.println("deliver charges are 10");
			}
		}
		if(distance >=6.1 && distance <=10)
		{
			if(orderamount>=0 && orderamount <=200)
			{
				System.out.println("deliver charges are 80");
			}
			if(orderamount>=201 && orderamount <=400)
			{
				System.out.println("deliver charges are 50");
			}
			if(orderamount>=401 && orderamount <=600)
			{
				System.out.println("deliver charges are 30");
			}
			if(orderamount>=600)
			{
				System.out.println("deliver charges are 20");
			}
		}
		if(distance >=10)
		{
			if(orderamount>=0 && orderamount <=200)
			{
				System.out.println("deliver charges are 90");
			}
			if(orderamount>=201 && orderamount <=400)
			{
				System.out.println("deliver charges are 60");
			}
			if(orderamount>=401 && orderamount <=600)
			{
				System.out.println("deliver charges are 40");
			}
			if(orderamount>=600)
			{
				System.out.println("deliver charges are 30");
			}
		}
	}

	public static void main(String[] args) {
		check(2,150);
		check(2,300);
		check(2,500);
		check(2,700);
		check(4,150);
		check(4,300);
		check(4,500);
		check(4,700);
		check(8,150);
		check(8,300);
		check(8,500);
		check(8,700);
		check(12,150);
		check(12,300);
		check(12,500);
		check(12,700);
		
	}

}
