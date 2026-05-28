package mar18assingment;

public class worwopinstancevariables {
	int a =10;

	void surya()
	{
		System.out.println("hii i am a method i didnt have return type and parameters ");
		
	}

	public static void main(String[] args) {
		worwopinstancevariables s1 = new worwopinstancevariables();
		s1.surya();
		System.out.println(s1.a);
	}

}
