package exam5;

public class constructoroverloading {
	constructoroverloading(int a)
	{
		System.out.println("the value of this customer is"+a);
	}
	constructoroverloading(String b)
	{
		System.out.println("the value of this customer is"+b);
	}

	public static void main(String[] args) {
		constructoroverloading c = new constructoroverloading("surya");

	}

}
