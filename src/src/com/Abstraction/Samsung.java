package src.com.Abstraction;

public class Samsung extends Mobile{

	@Override
	public void Display() {
		System.out.println("120Hz's Display");	
		System.out.println("--------------------------");
	}

	@Override
	public void Processor() {
		System.out.println("SnapDragon 8Gen processor");
		System.out.println("--------------------------");

	}

	@Override
	public void Battery(long a) {
		System.out.println(a+"Mah Battery");
		System.out.println("--------------------------");

	}

	@Override
	public void Updates() {
		super.Ram(8);
		System.out.println("Updates upto 5 years");	
		System.out.println("--------------------------");

	}
	public static void Wifi() {

		System.out.println("Wi-Fi 6 was supported");
		System.out.println("--------------------------");

	}
	public static void main(String[] args) {
		Samsung mob = new Samsung();
		System.out.println("Samsung A52 Mobile");
		System.out.println("--------------------------");

		mob.Display();
		mob.Processor();
		mob.Battery(4500);
		mob.Updates();
		Wifi();
	}

}
