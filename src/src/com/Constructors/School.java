package src.com.Constructors;

public class School {

		static String Schoolname;
		static String Dean;
		static String Mycourse;
		int roll=22;
		School (String name1,String name2,String name3){
			Schoolname=name1;
			Dean=name2;
			Mycourse=name3;
		}
		public static void Schooldetails(String Schoolname) {
			System.out.println("My School Name : "+Schoolname);
			System.out.println("----------------------------------------");
		}
		protected void Schooldetails(String Principal,String Dean) {
			System.out.println("School Prinicipal Name : "+Principal);
			System.out.println("School Dean Name : "+Dean);
			System.out.println("----------------------------------------");
		}
		void Schooldetails(int TotalStudents,int Playground) {
			System.out.println("Total Students in the School : "+TotalStudents);
			System.out.println("Total Playgrounds : "+Playground);
			System.out.println("----------------------------------------");
		}
		private void Schooldetails(String Mycourse,int TotalCourses) {
			System.out.println("My Course of Study : "+Mycourse);
			System.out.println("Total No.of coursers in School : "+TotalCourses);
			System.out.println("----------------------------------------");
		}
		public int Schooldetails(int rollno) {
			return rollno;
		}
		public static void main(String[] args) {
			School Ob = new School("Public school","Mahesh","General Science");
			Schooldetails(Schoolname);
			Ob.Schooldetails("Prakash",Dean);
			Ob.Schooldetails(30,2);
			Ob.Schooldetails(Mycourse, 4);
			System.out.println("My Roll number : "+Ob.Schooldetails(78));
			System.out.println("----------------------------------------");	
		}
	}

	


