package src.Companydemo;

final class Company1 {
	static String companyName="Hire 3X";
	static String companyLocation = "Bengaluru";
	String EmployeeName;
	String Department;
	String EmpID;
	int Age;
	String Ceo;
	Company1(){
		this.Ceo="Vijay Daniel";
		System.out.println("Ceo Name is "+Ceo);
		System.out.println("---------------------------------------");		

	}
	static void displayEmployees(Company1 details) {
		System.out.println("Company Name: "+companyName);
		System.out.println("Company Location: "+companyLocation);
		System.out.println("Employee Name: "+details.EmployeeName);
		System.out.println("Employee ID: "+details.EmpID);
		System.out.println("Employee Age: "+details.Age);
		System.out.println("Employee Department: "+details.Department);
		System.out.println("---------------------------------------");		
	}
	public static void greet() {
	System.out.println("Employee Details are displayed below");
	System.out.println("---------------------------------------");	
	}
	public static void Obj(Company Details) {
		System.out.println("Company Name: "+Company.companyName);
		System.out.println("Company Location: "+Company.companyLocation);
		System.out.println("Employee Name: "+Details.Name);
		System.out.println("Employee ID: "+Details.EmpID);
		System.out.println("Employee Age: "+Details.Age);
		System.out.println("Employee Department: "+Details.Department);
		System.out.println("---------------------------------------");
	}
	public static void main(String[] args) {
		Company1 mani = new Company1();
		
		greet();
		mani.EmployeeName="Manikanta";
		mani.Department="Testing";
		mani.Age=22;
		mani.EmpID="1790";
		displayEmployees(mani);
		
		
		Company mani1 = new Company();
		mani1.Name="name";
		mani1.Age=22;
		mani1.EmpID="B1790";
		mani1.Department="Test";
		Obj(mani1);
		
		
//		Company1 Emp1 = new Company1();        // calling from Company1 class
//		Company2 Emp2 = new Company2();        // calling from Company2 class
//		Company obj = new Company();           // calling from the current class
//		
//		
//		Emp1.displayEmployees("Manikanta Chellingi","H1790",22,"Development");
//		
//		Emp2.displayEmployees("Manikanta Chellingi","B1790",22,"API Engineer");
//		
//		System.out.println(Emp2.comp);        //calling final value from other class
	}	
}
