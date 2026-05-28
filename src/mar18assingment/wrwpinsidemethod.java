package mar18assingment;

public class wrwpinsidemethod {
	static void method1()
	{
		System.out.println("hii i am method1");
		method2();
		
	}
	static void method2()
	{
		System.out.println("i can also come with method1");
		
	}

	public static void main(String[] args) {
		method1();

	}

}
