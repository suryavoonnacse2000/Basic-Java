package apr16assignment;

public abstract class Bird {
	abstract void fly();
	

	public static void main(String[] args) {
		Sparrow d = new Sparrow();
		d.fly();
		Ostrich c = new Ostrich();
		c.fly();

	}

}
