package apr16assignment;

public abstract class Shape {
	abstract void area();

	public static void main(String[] args) {
		Square s = new Square();
		s.area();
		Circle c = new Circle();
		c.area();

	}

}
