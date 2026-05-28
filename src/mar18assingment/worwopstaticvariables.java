package mar18assingment;

public class worwopstaticvariables {
	static int a = 10;
	void surya()
	{
		System.out.println("hii i am a method i didnt have return type and parameters ");
		System.out.println("static variable in this class is " +a);
	}

	public static void main(String[] args) {
		worwopstaticvariables s1 = new worwopstaticvariables();
		s1.surya();
		//System.out.println("static variable in this class is " +a);
	}

}
