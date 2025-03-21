package src.com.Operators;

final class Operators1 {

	static int a = 10;
	static int b = 20;
	final static double pi = 3.14;
	int c;
	int d;
	int e;

	public static void add(int a,int b) {
		System.out.println("Addition : "+a+b);
	}
	public static void sub(int c,int d) {
		System.out.println("Subtraction : "+(c-d));
	}
	public void divi(int c,int d) {
		System.out.println("Division : "+(c/d));
	}
	public void Mod(int c,int d) {
		System.out.println("Modulus : "+(c%d));
	}
	public void inc(int c) {
		c+=5;
		System.out.println("Increment : "+c);
	}
	public void dec(int e) {
		//e-=2;
		System.out.println("Decrement: "+(e-2));
	}
	public void check(int e,int d) {
		if (e==10 && d== 10){
			System.out.println("Both are true");
		}
		else
			System.out.println("Both are false");
	}
	final static void pie() {
		System.out.println("Pi value :"+pi);		
	}
	public static void main(String[] args) {
		Operators op = new Operators();
		add(a, b);
		sub(3,2);
		op.divi(30, 5);
		op.Mod(5, 55);
		op.inc(10);
		op.dec(4);
		op.check(10,11);
		pie();
	}
	}
