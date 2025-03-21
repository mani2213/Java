package src.com.TypeCasting;

class Son extends Father{
	public void Multiply(int a,int b) {
		System.out.println("From Child class");
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		
		Father F = (Father)new Son(); //Up Casting     
		F.Add(4, 4);
		F.Greet();
		Son S=(Son)F;         //Down Casting
		S.Add(5, 5);
		S.Multiply(2, 2);
		System.out.println("Calling with sub class : ");
		S.Greet();
	}
}