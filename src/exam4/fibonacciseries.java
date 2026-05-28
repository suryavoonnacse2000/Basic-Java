package exam4;

public class fibonacciseries {

	public static void main(String[] args) {
		int a = 0;
		int b = 1; 
		System.out.print(a+" ");
		System.out.print(b+" ");
		for(int k = 1; k<=50;k++)
		{
			int c = a+b;
			System.out.print(c+" ");
			a=b;
			b=c;
			
		}

	}

}
