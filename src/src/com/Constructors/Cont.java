package src.com.Constructors;

public class Cont {
	int a;
	String b;
	String name;
	String Family1;
	String Family2;

	public Cont(){
		this("Manikanta","Aditi");

		a=1234;
		System.out.println("Constructor with no parameter was called from using THIS() from Details(parameter)");
		System.out.println(a);
		System.out.println("--------------------------------------");
	}
	public Cont(String name1,String name2) {
		this(6,"Meeting");


		Family1=name1;
		Family2=name2;
		System.out.println("Family Details");
		System.out.println("Family Party Organiser: "+Family1);
		System.out.println("My Brother name: "+Family2);
		System.out.println("--------------------------------------");
	}
	public Cont(int a,String name) {
		this("Example",4);


		System.out.println("Family");
		System.out.println("Family "+name);
		System.out.println("People "+a);
		System.out.println("--------------------------------------");
	}
	Cont(String name,int a){
		this.a=a;
		this.b=name;
		System.out.println("Constructor with parameter was called from object ");
		System.out.println(a);
		System.out.println(b);
		System.out.println("--------------------------------------");
	}

	public static void main(String[] args) {
		new Cont();
	}
}

