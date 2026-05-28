package exam4;

public class patternstar {

	public static void main(String[] args) {
		int n= 6;
		for(int r=1;r<=n;r++)
		{
			for(int c=1;c<=n-r;c++)
			{
				System.out.print(" ");
				
			}
			for(int v = 1; v<=r;v++)
			{
				System.out.print("*");
			}
			
			System.out.println();
		}

	}



}
