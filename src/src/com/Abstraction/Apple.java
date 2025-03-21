package src.com.Abstraction;

public class Apple extends Mobile {
	@Override
	public void Display() {
		System.out.println("90 Hz's Display");
		System.out.println("--------------------------");
	}

	@Override
	public void Processor() {
		System.out.println("Apple A14 Bionic processor");
		System.out.println("--------------------------");

	}

	@Override
	public void Battery(long a) {
		System.out.println(a+" mAh Battery");
		System.out.println("--------------------------");

	}

	@Override
	public void Updates() {
		super.Ram(6);
		System.out.println("Updates upto 6 years");
		System.out.println("--------------------------");

	}
	public static void Wifi() {

		System.out.println("Wi-Fi 6 was supported");
		System.out.println("--------------------------");

	}
	public static void main(String[] args) {
		Apple mob=new Apple();
		System.out.println("Iphone 12 Pro");
		System.out.println("--------------------------");

		mob.Display();
		mob.Processor();
		mob.Battery(2815);
		mob.Updates();
		Wifi();
	}

}