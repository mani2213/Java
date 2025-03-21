package src.com.Operators;

class Operator2 {
	public static int man=22;
	static int wo=33;
	int a;
	int b;
	private int c=44;
	final double pi=3.14;
	
	public static  int inter() {
		return man+wo;
	}
	public static int publicmethod(int a,int b) {
		return a+b;
	}
	private void privatemethod() {
		System.out.println("Pi value is (Privatemethod) "+pi);
	}
	final void finalmethod() {
		System.out.println("Addition of c & a: "+(c+a));
	}
	protected void protectedmethod() {
		System.out.println("This method is protected");
	}
	
	public static void main(String[] args) {
		Operator2 opp = new Operator2();
        System.out.println("Sum of man and women:(Public method) " + inter());
        System.out.println("Addition of a & b: "+publicmethod(10,20));
		opp.privatemethod();
		opp.finalmethod();
		opp.protectedmethod();
	}
}
