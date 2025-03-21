package src.com.Operators;

public class OperatorsDemo {
	public static int man=22;
	static int wo=33;
	static int a=10;
	static int b=20;
	int d;
	int g;
	static int ca=44;
	final static double pi=3.14;
	
	public void add(int a,int b) {
		int c =a+b;
		System.out.println("addition with parameters: "+c);
	}
	public void add1() {
		int a =20;
		int b=30;
		System.out.println("addition with no parameters: " +(a+b));
	}
	public int add2(int d) {
		int g= d+10;
		return g;
	}
	public int add3(int ca) {
		int x= ca+2;
		return x;
	}
	public void mul(int g) {
		int c = 5 * g;
		System.out.println(c);
	}
	public void mul2(int x) {
		int c = 10* x;
		System.out.println(c);
	}
	public static void main(String[] args) {
		OperatorsDemo obj = new OperatorsDemo();
		obj.add(a,b);
		obj.add1();
		int z=obj.add2(1);
		System.out.println(z);
		int cal = obj.add3(ca);
		System.out.println(cal);
		obj.mul(z);
		obj.mul2(2);
//		System.out.println(pi = 10);      //final value so it cannot be changed
	}
}
