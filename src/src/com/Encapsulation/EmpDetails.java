package src.com.Encapsulation;

public class EmpDetails {

	private String name;
	private int ID;
	private double salary;
	private double PF;


	public void Name(String a) {
		this.name=a;
	}

	public String Name() {
		return name;
	}

	public void empid(int b) {
		this.ID=b;
	}

	public int empid() {
		return ID;
	}

	public void Salary(double c) {
		this.salary=c;
	}

	public double Salary() {
		return salary;
	}
	public void pf(double d) {
		this.PF=d;
	}

	public double pf() {
		return salary-PF;
	}

}
