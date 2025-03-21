package src.com.Examples;

public class Btech {
	static String CollegeName;
	static String Principal;
	static String Mycourse;
	String Dean;
	String roll="20B21A4578";
	Btech (String name1,String name2,String name3){
		CollegeName=name1;
		Principal=name2;
		Mycourse=name3;
	}
	public static void Collegedetails(String Collegename) {
		System.out.println("My College Name : "+Collegename);
		System.out.println("----------------------------------------");
	}
	protected void Collegedetails(String Principal,String Dean) {
		System.out.println("College Prinicipal Name : "+Principal);
		System.out.println("College Dean Name : "+Dean);
		System.out.println("----------------------------------------");

	}
	void Collegedetails(int TotalStudents,int Playground) {
		System.out.println("Total NCC students in the College : "+TotalStudents);
		System.out.println("Total Playgrounds : "+Playground);
		System.out.println("----------------------------------------");

	}
	private void Collegedetails(String Name,String Mycourse,int TotalCourses,int Specialised) {
		System.out.println("My name : "+Name);
		System.out.println("My Course of Study : "+Mycourse);
		System.out.println("Total No.of courses in College : "+TotalCourses);
		System.out.println("Total CSE specialized courses in college : "+Specialised);
		System.out.println("----------------------------------------");

	}
	public String Collegedetails() {
		return roll;
	}
	
	public static void main(String[] args) {
		Btech Ob1 = new Btech("KIET","Revathi","Artificial Intellignece and Data Science");
		Collegedetails(CollegeName);
		Ob1.Collegedetails(Principal,"Prakash");
		Ob1.Collegedetails(30,2);
		Ob1.Collegedetails("Mani",Mycourse, 10,6);
		System.out.println("My Roll number : "+Ob1.Collegedetails());
		System.out.println("----------------------------------------");

		
		
	}
}







