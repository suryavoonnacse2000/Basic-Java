package mar27assignment;

public class atozpyramid {

	public static void main(String[] args) {
		//char q ='a';
		char c = 'A';
		for(int a = 1; c <= 'Z'; a++)
		{
			for(int b = 1; b<=a && c<='Z'; b++)
			{
				System.out.print(c);
				c++;
			}
			System.out.println();
		}
	}
}
