package mar23assignment;

public class restaurentorder {

	public static void main(String[] args) {
		String order = "sandwhich";
		String extraorder = "chips";
		switch(order)
		{
		case "sandwhich" :  
			if(extraorder == "chips")
			{
				System.out.println("order is "+order +" and " + extraorder);
			}
			else
			{
				System.out.println("order is "+order );
			}
			break;
		case "pasta" : 
			if(extraorder == "garlicbread")
			{
				System.out.println("order is "+order +" and " + extraorder);
			}
			else
			{
				System.out.println("order is "+order );
			}
			break;

	}

}
}
