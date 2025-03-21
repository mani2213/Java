package src.com.Abstraction;

public class Company1 extends Company{
	
	Company1(){
		this.a=10;
	}
	@Override
	public void CompanyName() {
		System.out.println("Company Name : Simplify3x");
	}

	@Override
	public void EmployeeCount(long a) {
		System.out.println("Total Employees : "+a);			
	}

	@Override
	public void Domain() {
		System.out.println("Domain : QA Testing");			
	}

	@Override
	public void TotalLocations(int a) {
		System.out.println("Total Locations : "+a+" Globally");			
	}
	@Override
	public void Based() {
		System.out.println("Product Based Company "+Company.a);		
	}

	public static void main(String[] args) {
		Company1 comp = new Company1();
		comp.CompanyName();
		CompanyCeo("Vijay Daniel");
		CompanyLoc("Banglore");
		comp.TotalLocations(3);
		comp.EmployeeCount(500);
		comp.Domain();
		comp.Based();	
		}
	}








