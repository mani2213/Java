package src.com.Overriding;

public class Details extends School {
	@Override
	public void Schooldetails(String StudentName,int Age,int Rollno) {
		super.Schooldetails();
		super.Schooldetails("Mani",22,47);
		System.out.println("Student Name : "+StudentName);
		System.out.println("Student Age : "+Age);
		System.out.println("Student Roll Number : "+Rollno);
		System.out.println("From child class");
	}
	public static void main(String[] args) {
		Details obj = new Details();
		obj.Schooldetails();
		obj.Schooldetails("Rohith Kumar",21,49);
	}
}
