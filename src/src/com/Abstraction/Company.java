package src.com.Abstraction;

public abstract class Company {
	
	public abstract void CompanyName();
	public abstract void EmployeeCount(long a);
	public abstract void Domain();
	public abstract void TotalLocations(int a);
	public abstract void Based();
	
	public static int a;
	
	static void CompanyCeo(String a) {
		System.out.println("Ceo name : "+a);
	}
	static void CompanyLoc(String a){
		System.out.println("Company Location : "+a);
	}
	
}
