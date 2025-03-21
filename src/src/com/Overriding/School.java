package src.com.Overriding;

public class School {
	final String Schoolname= "Delhi Public School";

	public void Schooldetails() {
		System.out.println("My School Name : "+Schoolname);
		System.out.println("----------------------------------------");
	}

	public void Schooldetails(String StudentName,int Age,int Rollno) {
		System.out.println("Student Name : "+StudentName);
		System.out.println("Student Age : "+Age);
		System.out.println("Student Roll Number : "+Rollno);
		System.out.println("From Parent Class");
		System.out.println("----------------------------------------");
	}

	public static void main(String[] args) {
		School Ob = new School();
		Ob.Schooldetails();
		Ob.Schooldetails("Surya",22,20);		
	}
}





