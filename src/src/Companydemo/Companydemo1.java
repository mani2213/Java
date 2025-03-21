package src.Companydemo;

public class Companydemo1 extends Company{
	static int count = 3;
	String Name;
	int Age;
	String Department;
	public static void HR1(Companydemo1 Details) {
		System.out.println("Employee Name: "+Details.Name);
		System.out.println("Employee Age: "+Details.Age);
		System.out.println("Employee Department: "+Details.Department);
		System.out.println("--------------------------------------------");
	}
	public  void HR2(Companydemo1 Details) {
		System.out.println("Employee Name: "+Details.Name);
		System.out.println("Employee Age: "+Details.Age);
		System.out.println("Employee Department: "+Details.Department);
		System.out.println("--------------------------------------------");

	}
	public static void main(String[] args) {
		System.out.println("Total employees count :"+count);
		Companydemo1 mani = new Companydemo1();
		mani.Name = "Mani";
		mani.Age= 22;
		mani.Department = "Development";
		Companydemo1 santosh = new Companydemo1();
		santosh.Name = "Santhosh";
		santosh.Age= 24;
		santosh.Department = "API";
		HR1(mani);
		HR1(santosh);
		displayEmp(mani);

		//Companydemo1 new2 = new Companydemo1();
		santosh.HR2(santosh);
		
	}

}
