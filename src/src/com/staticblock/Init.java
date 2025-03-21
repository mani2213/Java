package src.com.staticblock;

public class Init {
	String name;
	String Nname;
	String location;
	{
		name = "Simplify3x";
		location="Bengaluru";
		System.out.println("Instance Initializer Block is executed first");
	}
	{
		Nname = "Hire3x";
	}
	Init(){
		System.out.println("Constructor is executed");
		System.out.println("---------------------------");
	}
	public void display() {
		System.out.println("Company Name : "+name);
		System.out.println("Location : "+location);
		System.out.println("---------------------------");

	}
	public void display1() {
		System.out.println("Company Name : "+Nname);
		System.out.println("Location : "+location);
		System.out.println("---------------------------");


	}
	public static void main(String[] args) {
		Init obj = new Init();
		obj.display();
		obj.display1();
	}

}
