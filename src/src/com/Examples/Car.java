package src.com.Examples;

public class Car {
	private String brand;
	private String model;
	private int speed;
	private double fuelLevel;


	public Car(String carBrand, String carModel) {
		brand = carBrand;  
		model = carModel;  
		speed = 0; 
		fuelLevel= 5;
	}

	public void start() {
		if (fuelLevel > 0) {
			System.out.println(brand + " " + model + " is starting...");
		} else {
			System.out.println("Cannot start the car. Fuel tank is empty!");
		}
	}

	public void accelerate(int increment) {
		if (fuelLevel > 0) {
			speed += increment;
			System.out.println(brand + " " + model + " accelerated to " + speed + " km/h.");
		} else {
			System.out.println("Out of fuel! Please refuel the car.");
		}
	}

	public void brake(int decrement) {
		if (speed > 0) {
			speed -= decrement;
			System.out.println(brand + " " + model + " slowed down to " + speed + " km/h.");
		} else {
			System.out.println(brand + " " + model + " is already stopped.");
		}
	}

	public void refuel(double liters) {
		fuelLevel += liters;
		System.out.println("Refueled " + liters + " liters. Current fuel level: " + fuelLevel + " liters.");
	}
	public static void main(String[] args) {

		Car myCar = new Car("Toyota", "Supra");
		myCar.start();
		myCar.accelerate(20);
		myCar.brake(5);
		myCar.refuel(10);
		//SportsCar car1=new SportsCar();
		//car1.Nitrous();
		

	}
}

