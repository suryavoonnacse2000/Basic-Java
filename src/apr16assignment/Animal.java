package apr16assignment;

public class Animal {
	void sound()
	{
		System.out.println("animal sounds");
	}

	public static void main(String[] args) {
		Dog d = new Dog();
		d.sound();
		Cat c = new Cat();
		c.sound();

	}

}
