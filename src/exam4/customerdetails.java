package exam4;

public class customerdetails {
	int custid;
	String name;
	String email;
	customerdetails(int custid, String name, String email)
	{
		this.custid = custid;
		this.name = name;
		if (email.contains("@"))
		{
			this.email = email;
		}
		else
		{
			this.email = "invalid format";
		}
		
		System.out.println("customer id is "+this.custid);
		System.out.println("customer name is "+this.name);
		System.out.println("customer email is "+this.email);
	}

	public static void main(String[] args) {
		customerdetails c = new customerdetails(4, "surya","surya@gmail.com");

	}

}
