package src.com.Overriding;

public class Office extends Building {
	@Override
	public void Build(String type) {
		super.Build("Mall");
		
		System.out.println("Type of Building : "+type);
		System.out.println(type+" is not accesible for the Public");
		System.out.println("--------------------------------------");
	}
	public static void main(String[] args) {
		Office O =new Office();
		O.Build("WorkPlace");
		O.Build("Simplify3X",10);
		O.Build("Brown","Bengaluru, Malasiya ,Atlanta");
		O.Build(20,10,1);
	}

}
