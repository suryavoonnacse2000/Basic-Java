package mar27assignment;

public class employeesandsalaries {

	public static void main(String[] args) {
		String employee = "waiter";
		switch(employee)
		{
		case "waiter" :
			System.out.println("salary for waiter is 6000");
			break;
		case "server" :
			System.out.println("salary for server is 16000");
			break;
		case "manager" :
			System.out.println("salary for manager is 60000");
			break;
		default :
			System.out.println("no such designation ");
		}

	}

}
