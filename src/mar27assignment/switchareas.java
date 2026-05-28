package mar27assignment;

public class switchareas {

	public static void main(String[] args) {
		int length = 10;
		int breadth = 20;
		int radius = 5;
		int height  = 10;
		double area;
		String shape = "triangle";
		switch(shape)
		{
			case  "rectangle" : 
				area = length *breadth ;
				System.out.println("area is "+area);
			break;
			case  "square" : 
				area = length * length ;
				System.out.println("area is "+area);
			break;
			case  "circle" : 
				area = 3.14 * radius *radius;
				System.out.println("area is "+area);
			break;
			case  "triangle" : 
				area =  0.5 * breadth * height ;
				System.out.println("area is "+area);
			break;
			
			default : System.out.println("NO shape found");
			break;

			
			
		}
	}

}
