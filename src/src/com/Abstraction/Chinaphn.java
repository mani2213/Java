package src.com.Abstraction;

public class Chinaphn extends Mobile {

	
		@Override
		public void Display() {
			System.out.println("180 Hz's Display");
			System.out.println("--------------------------");
		}

		@Override
		public void Processor() {
			System.out.println("SnapDragon 10Gen+ processor");
			System.out.println("--------------------------");

		}

		@Override
		public void Battery(long a) {
			System.out.println(a+" mAh Battery");
			System.out.println("--------------------------");

		}

		@Override
		public void Updates() {
			super.Ram(16);
			System.out.println("Updates upto 12 years");
			System.out.println("--------------------------");

		}
		public static void Wifi() {

			System.out.println("Wi-Fi ~ was supported");
			System.out.println("--------------------------");

		}
		public static void main(String[] args) {
			Chinaphn mob=new Chinaphn();
			System.out.println("China Android Pro Max");
			System.out.println("--------------------------");

			mob.Display();
			mob.Processor();
			mob.Battery(8000);
			mob.Updates();
			Wifi();
		}

	}