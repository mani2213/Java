package src.com.Overriding;

public class College extends Building {
	int cls;

	public College() {

		System.out.println("Constructing a College Building");
		System.out.println("--------------------------------------");

	}
	void Classes(int classes) {
		this.cls=classes;
		System.out.println("Total Class Rooms : "+classes);
		System.out.println("--------------------------------------");

	}
	void Classes() {
		super.Build(50,50,4);
		super.Build("White","KR Puram");
		System.out.println("Only Students and Faculty can access this place");
		System.out.println("--------------------------------------");

	}


	public static void main(String[] args) {
		College C = new College();
		C.Build("EP Medical College",5);
		//C.Build("White","KR Puram");
		//C.Build(50,50,4);
		C.Classes(20);
		C.Classes();
	}

}
