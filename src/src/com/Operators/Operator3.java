package src.com.Operators;

public class Operator3 {
	//	public static int a=10;
	//	static int b=20;
	//	int c;
	//	int d;
	//	private int e=32;
	//	final static double pi = 3.14;
	//	public void add(int a,int b) {
	//		int c = a+b;
	//		System.out.println("Addition with two parameters: "+c);
	//	}
	//	public void add2() {
	//		int a=10;
	//		int b=20;
	//		int c=a+b;
	//		System.out.println("Addition with no parameters: "+c);
	//	}
	//	public int add3(int a) {
	//		int c = 10+a;
	//		return c;
	//	}
	//	public int add4(int a) {
	//		int c= 20-a;
	//		return c;
	//	}
	//	public void mul(int a) {
	//		int c = a*10;
	//		System.out.println("add4 output as mul input: "+c);
	//	}
	//	public Boolean even(int number) {
	//		return number % 2==0;
	//		
	//	}
	//	public String hello(String company) {
	//		return "Hello, Welcome to the "+company+" Private Limited";
	//	}
	//	public static void main(String[] args) {
	//		
	//		Operator3 obj=new Operator3();
	//		obj.add(1,2);
	//		obj.add2();
	//		int x=obj.add3(1);
	//		System.out.println("Addition with one number: "+x);
	//		int y= obj.add4(1);
	//		System.out.println("Subtraction with one number: "+y);
	//		obj.mul(y);
	//		String z=obj.hello("Simplify3x");
	//		System.out.println(z);
	//		Boolean z1 = obj.even(2);
	//		System.out.println("is 2 is even ? " +z1);
	//	}
	//}







	static int a=10;
	static int b=20;
	int c;
	int d;
	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	public static  int sub() {
		return a+b;
	}

	public static void main(String[] args) {
		Operators1 demo1=new Operators1();
		Operator2 demo = new Operator2();
		Operator3 obj = new Operator3();
		obj.add(2, 3);
		System.out.println(sub());
		
		
		System.out.println("-----------------------------------");
		
		System.out.println(Operator2.man);  // from Operator2 global variables	
		System.out.println(Operator2.wo);
		//demo.pie();                       // private ,it was not visible
		//System.out.println(demo.c); 
		System.out.println(Operator2.publicmethod(10,20)); // addition of two numbers
		demo.protectedmethod();
		demo.finalmethod();
		System.out.println("-----------------------------------");
		
		System.out.println("Value of a from 1st class: "+Operators1.a);
		System.out.println(demo1.c);
		Operators1.add(20,40);
		//Operators1.main(args);        //imports all outputs from Oper1 class
		Operators1.pie();
		System.out.println("-----------------------------------");
		
		OperatorsDemo demo2=new OperatorsDemo();
		demo2.mul2(3);
	}
}
