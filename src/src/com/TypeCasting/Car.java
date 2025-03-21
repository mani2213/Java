package src.com.TypeCasting;

public class Car {
	public void Engine() {
		System.out.println("Random Engine");
		System.out.println("---------------------");
	}
	public static void main(String[] args) {
		Car car = new Audi();
		car.Engine();
	}
}
class Audi extends Car{
	public void Engine() {
		System.out.println("V6 Engine");
		System.out.println("---------------------");
	}
}
class Volvo extends Car{
	public void Engine() {
		System.out.println("V8 Engine");
		System.out.println("---------------------");
	}
}
class Suzuki extends Car{
	public void Engine() {
		System.out.println("V4 Engine");
		System.out.println("---------------------");
	}
	
}
