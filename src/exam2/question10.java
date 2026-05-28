package exam2;

public class question10 {
	void ram()
	{
		System.out.println("my name is ram");
		surya();
	}
	static String surya()
	{
		String s = "manikanta";
		System.out.println("my name is" +s);
		return s;
	}

	public static void main(String[] args) {
		question10 q10 = new question10();
		q10.ram();
		
	}

}
