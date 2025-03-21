package src.com.Abstraction;

public abstract class Mobile {
	
	public abstract void Display();
	public abstract void Processor();
	public abstract void Battery(long a);
	public abstract void Updates();
	public static void Ram(int a) {
		System.out.println(a+" GB Ram ");
		System.out.println("--------------------------");

	}
	public static void Wifi() {
		System.out.println("Latest wifi driver supports");
		System.out.println("--------------------------");
	}
	public static void main(String[] args) {
		Ram(8);
		Wifi();
	}
}
