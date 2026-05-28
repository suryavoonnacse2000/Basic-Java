package mar27assignment;

public class switchtypesofpolygon {

	public static void main(String[] args) {
		String month = "dec";
		char a = 'a';
		if(month == "jan" || month == "feb" || month == "dec" || month == "nov" || month == "oct" || month == "sep")
		{
			
			a = 'g';
		}
		else if(month == "mar" || month == "apr" || month == "may")
		{
			
			a = 'c';
		}
		else if(month == "jun" || month == "jul" || month == "aug")
		{
			
			a = 'l';
		}
		switch(a)
		{
		case 'g':
			System.out.println("winter");
			break;
		case 'c':
			System.out.println("summer");
			break;
		case 'l':
			System.out.println("rainy");
			break;
		default :
			System.out.println("no month");
			break;
			
		}
	}

}
