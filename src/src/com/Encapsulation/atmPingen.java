package src.com.Encapsulation;

public class atmPingen {
	public static void AtmPinset() {
		Atm obj = new Atm();
		obj.setPin(1452);
		System.out.println("Set your 4 Digit Pin  ");
		System.out.println("Your new Pin : "+obj.getPin());
		
	}

	public static void main(String[] args) {
		AtmPinset();
	}
}
