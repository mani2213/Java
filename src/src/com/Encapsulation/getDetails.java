package src.com.Encapsulation;

public class getDetails {
	public static void Empdetails() {
		EmpDetails obj = new EmpDetails();
		obj.Name("Manikanta");
		obj.empid(3434);
		obj.Salary(24867);
		obj.pf(1800);
		System.out.println("Employee Name : "+obj.Name());
		System.out.println("Employee ID : "+obj.empid());
		System.out.println("Employee Salary : "+obj.Salary()+" Rupees");
		System.out.println("Salary after PF deduction : "+obj.pf()+" Rupees");
		System.out.println("-------------------------------------------");

	}
	public static void main(String[] args) {
		Empdetails();
		EmpDetails obj = new EmpDetails();
		obj.Name("MDS");
		obj.empid(336);
		obj.Salary(39400.23);
		obj.pf(1800.15);
		System.out.println("Employee Name : "+obj.Name());
		System.out.println("Employee ID : "+obj.empid());
		System.out.println("Employee Salary : "+obj.Salary()+" Rupees");
		System.out.println("Salary after PF deduction : "+obj.pf()+" Rupees");
	}
}
