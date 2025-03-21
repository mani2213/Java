package src.Companydemo;

public class Company2 {
	static String companyName="Bominco";
	static String companyLocation = "Bengaluru";
	String EmployeeName;
	String Department;
	private static String EmpID="B1790";
	int Age;
	final int comp=22;
	static void displayEmployees(Company2 Emp) {
		System.out.println("Company Name: "+companyName);
		System.out.println("Company Location: "+companyLocation);
		System.out.println("Employee Name: "+Emp.EmployeeName);
		System.out.println("Employee ID: "+EmpID);
		System.out.println("Employee Age: "+Emp.Age);
		System.out.println("Employee Department: "+Emp.Department);
		System.out.println("---------------------------------------");		
	}
	public static void main(String[] args) {
		
		Company2 mani = new Company2();
		mani.EmployeeName="Manikanta";
		//mani.EmpID();
		mani.Age=22;
		mani.Department="Testing";
		displayEmployees(mani);
		Company2 sant = new Company2();
		sant.EmployeeName="Santhosh";
		sant.Age=24;
		sant.Department="Testing";
		EmpID="B1794";
		displayEmployees(sant);
		

		
		//System.out.println(Emp.EmpID);
	}
}
