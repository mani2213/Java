package src.com.Constructors;

public class Oper {
	private int a;
	private int b;
	Oper (int aa,int bb){
		a=aa;
		b=bb;
		
	}
	public void add() {
		System.out.println("The addition of two numbers : "+(a+b));
	}
	public void sub() {
		System.out.println("The subtraction of two numbers : "+(a-b));
	}
	public static void main(String[] args) {
		Oper ne = new Oper(1,2);
//		ne.a=2;
//		ne.b=4;
		ne.add();
		ne.sub();
		
	}
}
