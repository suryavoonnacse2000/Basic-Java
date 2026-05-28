package mar23assignment;

public class petadoption {
	static void check(String type , int age)
	{
		if(type == "dog")
		{
			if(age == 10)
			{
				System.out.println("avaiable");
			}
			if(age == 30)
			{
				System.out.println("avaiable");
			}
		}
		if(type == "cat")
		{
			if(age == 20)
			{
				System.out.println("avaiable");
			}
			if(age == 60)
			{
				System.out.println("not avaiable");
			}
			if(age == 35)
			{
				System.out.println("avaiable");
			}
		}
		if(type == "other")
		{
			if(age == 20)
			{
				System.out.println("avaiable");
			}
			if(age == 60)
			{
				System.out.println("not avaiable");
			}
			if(age == 35)
			{
				System.out.println("avaiable");
			}
		}
	}

	public static void main(String[] args) {
		check("dog",10);
		check("dog",30);
		check("cat",20);
		check("cat",35);
		check("cat", 60);
		check("other", 20);
		check("other", 60);
		check("other", 35);

	}

}
