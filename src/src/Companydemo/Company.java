package src.Companydemo;

public class Company {
	static String companyName="Simplify3x";
	static String companyLocation = "Bengaluru";
	final static String companyCeo="Vijay Daniel";
	String Name;
	String Department;
	String EmpID="S1790";
	int Age;
	static void displayEmp(Company details) {
		System.out.println("Company Name: "+companyName);
		//System.out.println("Company Ceo Name: "+companyCeo);
		System.out.println("Company Location: "+companyLocation);
		System.out.println("Employee Name: "+details.Name);
		System.out.println("Employee ID: "+details.EmpID);
		System.out.println("Employee Age: "+details.Age);
		System.out.println("Employee Department: "+details.Department);
		System.out.println("---------------------------------------");		
	}
	public static void main(String[] args) {
		Company mani = new Company();
		System.out.println("Company CEO Name: "+companyCeo);
		System.out.println("---------------------------------------");
		mani.Name = "Manikanta Chellingi";
		//mani.EmpID="S1790";
		mani.Age= 22;
		mani.Department = "Development";
		displayEmp(mani);
		//System.out.println(Company1.companyName);
		//System.out.println(Company1.companyLocation);
	}	
}
