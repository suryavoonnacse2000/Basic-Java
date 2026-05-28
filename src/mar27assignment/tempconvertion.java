package mar27assignment;

public class tempconvertion {

	public static void main(String[] args) {
		double celcius = 32;
		double fahrenheit = 90;
		String choose = "f to c";
		switch(choose)
		{
			case  "c to f" : 
				fahrenheit = (celcius * 9/5)+32;
				System.out.println("fahrenheit is "+fahrenheit);
			break;
			case  "f to c" : 
				celcius = (fahrenheit-32)*5/9 ;
				System.out.println("celcius is "+celcius);
			break;
			default : System.out.println("incorrect information");
			break;

			
			
		}
	}

}
