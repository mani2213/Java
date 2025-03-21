package src.com.TypeCasting;

class Showroom extends Car{
	public static void main(String[]args) {
		Showroom obj = new Showroom();
		obj.Engine();

		Car audi = new Audi();
		Customer.drive(audi);

		Car volvo = new Volvo();
		Customer.drive(volvo);

		Car suzuki = new Suzuki();
		Customer.drive(suzuki);
	}
}
class Customer{
	public static void drive(Car obj) {
		obj.Engine();
	}
}
