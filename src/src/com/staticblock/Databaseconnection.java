package src.com.staticblock;

public class Databaseconnection {
	int a;
	int b;
	static {                      //static method
		int a=1+2-3;
		System.out.println("i am in static block : "+a);
		System.out.println("i am establishing data base connection");
	}                            //instance initilizating method
	{       
		a=1+4-1;
		System.out.println(a);
	}
	Databaseconnection(){
		this(30);
		b=20;
		System.out.println("i am in constructor : "+a);
	}
	Databaseconnection(int a){
		b=20;
		System.out.println("i am in 1 constructor : "+a);
	}
	public static void main(String[] args) {
		System.out.println("i am in main method");
		Databaseconnection db= new Databaseconnection();
		Databaseconnection db1= new Databaseconnection();


	}

}
