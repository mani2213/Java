package src.com.Examples;

public class Building {

	public String build() {
		return "A basic building";
	}

	private void build(String type) {
		System.out.println("Building a "+type+ ".");
		System.out.println("---------------------------------------------");
	}

	protected void build(String type, int floors) {
		System.out.println("Building a "+type+ " with "+floors+ " floors.");
		System.out.println("---------------------------------------------");

	}

	public void build(String type, int floors, String color) {
		System.out.println("Building a "+color+ " " +type+ " with " +floors+ " floors.");
		System.out.println("---------------------------------------------");

	}

	public void build(String type, int floors, String color, String location) {
		System.out.println("Building a " + color + " " + type + " with " + floors + " floors in " + location + ".");
		System.out.println("---------------------------------------------");

	}

	public static void main(String[] args) {
		Building b = new Building();

		System.out.println( b.build());
		System.out.println("---------------------------------------------");

		b.build("House");                           
		b.build("Office", 10);                      
		b.build("Apartment", 15, "Blue");           
		b.build("Mall", 5, "Red", "Downtown");      
	}
}



