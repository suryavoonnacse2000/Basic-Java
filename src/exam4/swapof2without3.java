package exam4;

public class swapof2without3 {

	public static void main(String[] args) {
		int a =10;
		int b = 5;
		System.out.println("before swap ");
		System.out.println(a);
		System.out.println(b);
		a =a + b;
		b = a-b;
		a = a-b;
		System.out.println("after swap ");
		System.out.println(a);
		System.out.println(b);

	}

}
