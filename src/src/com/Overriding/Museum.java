package src.com.Overriding;

public class Museum extends Building{
	@Override
	public void Build(String type) {
		super.Build();
		super.Build("Museum", 4);
		super.Build("White","WhiteField");
		System.out.println("Type of Building : "+type);
		System.out.println("All Public people can access this place");
		System.out.println("--------------------------------------");
	}

	public static void main(String[] args) {
		Museum M =new Museum();
		M.Build("Museum");
	}

}
