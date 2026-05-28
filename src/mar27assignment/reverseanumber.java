package mar27assignment;

public class reverseanumber {

	public static void main(String[] args) {
		int n = 2549;
		int o= 0;
		for(int i=n;i>0;i=i/10)
		{
			int s = i%10;
			o = o*10+s;
		}
		System.out.println(o);


	}

}
