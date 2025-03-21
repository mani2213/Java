package src.com.ExceptionHandling;

public class FinallyClass {
	public static void Arr() {
		int[] ar=new int[2];
		ar[0]=1;
		ar[1]=3;
		ar[2]=5;
		
	}
	public static void add(int a,int b) {
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		try {
			Arr();
			
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
		finally {
			add(1,2);
			System.out.println("Finally block");
		}
	}

}
