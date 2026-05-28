package mar27assignment;

public class sumofodd1to20 {

	public static void main(String[] args) {
		int a =0;
		for(int h=1; h<=20; h++)
		{
			if(h%2 != 0)
			{
				
				a=a+h;
				
			}
		}
		System.out.println(a);

	}

}
