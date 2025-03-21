
package src.com.Inherit;
public class School {
	static String Schoolname="Simplify Public School";
	String Principal;
	String Dean;
	String Workers;
	String names;
	int WorkTime;
	String Teacher;
	int Teacherid;
	String Dept;
	static int Totalstaff=6;
	
	public School() {
		this.Principal="Viswanadth";
		this.Dean="Don";
		
	}
	School(String Te1,int Teid,int hours,String Staff) {
		this();
		Teacher=Te1;
		Teacherid=Teid;
		WorkTime=hours;
		Dept=Staff;
	}
	School(int Teid,String Te1,int hours,String Staff) {
		Teacher=Te1;
		Teacherid=Teid;
		WorkTime=hours;
		Dept=Staff;
	}
	void Mds() {
		System.out.println("Teacher name: "+Teacher);
		System.out.println("Teacher ID: "+Teacherid);
		System.out.println("Shift Hours : "+WorkTime);
		System.out.println("Type of Staff : "+Dept);
		System.out.println("-----------------------------");
	}
	void Worker(String name,int time,String Dept) {
		System.out.println("Name of the worker : "+name);
		System.out.println("Shift Hours : "+time);
		System.out.println("Type of Staff : "+Dept);

		System.out.println("-----------------------------");
	}
	public void Dean1(String Dept) {
		System.out.println("School Dean Name: "+Dean);
		System.out.println("Type of Staff : "+Dept);
		System.out.println("-----------------------------");
	}
	public static int totalTeachers(int a) {
		return  (a+Totalstaff);
	}
	private  void teachers() {
		System.out.println("Prinicipal Name : "+Principal);
		System.out.println("-----------------------------");
	}
	public static void main(String[] args) {
		System.out.println("School Name : "+Schoolname);
		System.out.println("-----------------------------");
		School obj = new School();
		obj.Dean1("Management");
		System.out.println("Total Staff Count: "+totalTeachers(3));
		obj.teachers();
		School sc=new School("Mani",20,8,"Teaching Staff");
		sc.Mds();
		School fu=new School(30,"Malatesh",9,"Teaching Staff");
		fu.Mds();
		School Wo =new School();
		Wo.Worker("Rohith",9,"Cleaning Staff");
		fu.Worker("Siddardh",3,"Cleaning Staff");
	}
}
