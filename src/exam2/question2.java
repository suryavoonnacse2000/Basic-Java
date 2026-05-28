package exam2;

public class question2 {
	float interest(int p, int t, float r)
	{
		return ((p*t*r)/100);
	}

	public static void main(String[] args) {
		question2 q2 = new question2(); 
		System.out.println(q2.interest(50000, 12, 8.5f));
		

	}

}
