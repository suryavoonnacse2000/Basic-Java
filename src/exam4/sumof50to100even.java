package exam4;

public class sumof50to100even {

	public static void main(String[] args) {
		int n = 0;
		for(int k=50;k<=100;k++)
		{
			if(k%2==0)
			{
				n= n+k;
			}
		}
		System.out.println(n);

	}

}
