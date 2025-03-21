package src.com.Overriding;

public class Apartment extends Building {
	@Override
	public void Build(String type) {
		System.out.println("Type of Building : "+type);
		System.out.println("All Public people can't access this place");
		System.out.println("--------------------------------------");
	}
	public static void main(String[] args) {
		Apartment A = new Apartment();
		A.Build("Private Property");
		A.Build("Sobha City Apartments", 25);
		A.Build("Grey","Bharatiya City Circle");
		A.Build(50,30,15);
	}

}
