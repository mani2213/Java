package src.com.Examples;

public class Details {
	int a;
	String b;
	String Family1;
	String Family2;
	static String Ceo;
	Details(){
		Ceo="Vijay Daniel";
	}
	static String Brave="For a thousand years";
	public void myDetails(String name,String Address,long phone) {
		System.out.println("My Details");
		System.out.println("My name : "+name);
		System.out.println("My Address : "+Address);
		System.out.println("My Phone number : "+phone);
		System.out.println("--------------------------------------");
	}
	public static void myDetails(String Friendname1,String Friendname2,String Friendname3) {
		System.out.println("My Friends Names");
		System.out.println("My Friend 1 name: "+Friendname1);
		System.out.println("My Friend 2 name: "+Friendname2);
		System.out.println("My Friend 3 name: "+Friendname3);
		System.out.println("--------------------------------------");
	}
	private void myDetails(String company,String branch) {
		System.out.println("Work Place Information");
		System.out.println("Company name: "+company);
		System.out.println("Company Ceo: "+Ceo);
		System.out.println("Current Department: "+branch);
		System.out.println("--------------------------------------");	
	}
		
	public static String myDetails(String B) {
		B= Brave;
		return B;
	}
	public static void myDetails() {
		int i,j=1;
		for(i=1;i<=10;i++) {
			System.out.println(i+"  "+j++);
		}	
		System.out.println("--------------------------------------");
	}
	public static void main(String[] args) {
		Details obj = new Details();
		obj.myDetails("Manikanta Chellingi","Bengaluru",7032902811L);
		myDetails("Waste Fellow","Dumb Fellow","Hopeless Fellow");
		obj.myDetails("Simplify3x","Testing");
		myDetails();
		System.out.println(myDetails(Brave));
		
		
		System.out.println("--------------------------------------");
	}
}
