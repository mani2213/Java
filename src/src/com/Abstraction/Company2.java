package src.com.Abstraction;

public class Company2 extends Company{

	public static void main(String[] args) {
		Company2 com = new Company2();
		com.CompanyName();
		CompanyCeo("Salil Parekh");
		CompanyLoc("Banglore");
		com.TotalLocations(50);
		com.EmployeeCount(347000);
		com.Domain();
		com.Based();
		
	}

	@Override
	public void CompanyName() {
		System.out.println("Company Name : Infosys");
	}

	@Override
	public void EmployeeCount(long b) {
		System.out.println("Total Employees : "+b);			
	}

	@Override
	public void Domain() {
		System.out.println("Domain : Enterprise Solutions & Digital Services");			
	}

	@Override
	public void TotalLocations(int a) {
		System.out.println("Total Locations : "+a+" Globally");			
	}

	@Override
	public void Based() {
		System.out.println("Service Based Company");		
		
	}

}
