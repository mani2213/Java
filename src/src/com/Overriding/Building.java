package src.com.Overriding;

public class Building {

	public void Build() {
		System.out.println("Constructing a Building");
		System.out.println("--------------------------------------");

	}
	public void Build(String type) {
		System.out.println("Type of Building : "+type);
		System.out.println("All Public people can access this place");
		System.out.println("--------------------------------------");
	}
	public void Build(String Name,int floors) {
		System.out.println("Name of the Building : "+Name);
		System.out.println("Total Floors of Plan : "+floors);
		System.out.println("--------------------------------------");

	}
	public void Build(String color, String location) {
		System.out.println("Color of the Building : "+color);
		System.out.println("Location of the Building : "+location);
		System.out.println("---------------------------------------------");
	}
	public void Build(int Parking,int bikes,int Lift) {
		System.out.println("Total slots parking for Bikes : "+bikes);
		System.out.println("Total slots parking for Cars : "+Parking);
		System.out.println("Total Lifts  : "+Lift);
		System.out.println("--------------------------------------");
	}
	
	
	public static void main(String[] args) {
		Building B =new Building();
		B.Build();
		B.Build("MALL");
		B.Build("Bharatiya City Of Banglore",6);
		B.Build("Blue","Bengaluru");
		B.Build(25,10,1);
		
	}

}
