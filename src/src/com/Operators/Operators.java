package src.com.Operators;

public class Operators {
	static int a = 10;
	static int b = 20;
//	int c;
//	int d;
//	int e;
//	int f;

	public static void add(int a,int b) {
		System.out.println("Addition : "+(a+b));
	}
	public static void sub(int a,int b) {
		System.out.println("Subtraction : "+(a-b));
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
		e-=1;
		System.out.println("Decrement: "+e);
		
	}
	public void check(int e,int f) {
		if (e==10 && f== 10){
			System.out.println("Both are true");
		}
		else
			System.out.println("Both are false");

	}
	public static void main(String[] args) {
		Operators op = new Operators();
		add(a,b);
		sub(3,2);
		op.divi(30, 5);
		op.Mod(5, 55);
		op.inc(10);
		op.dec(4);
		op.check(10,10);



	}
}

