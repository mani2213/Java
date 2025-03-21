package src.com.staticblock;

public class StaticMeth {
	int a=11;
	static {        //Static block
		int a=2*5-3*7-1/2;
		System.out.println(a);
		System.out.println("From Static Method");
		System.out.println("----------------------------");
	}

	{               //instance intitlisation block
		int a = 5*2*1*3-2/4;
		System.out.println(a+" From Instance Method");
		System.out.println("----------------------------");

	}

	StaticMeth(int b){
		int c=b+3;
		System.out.println(c+" From 1st Constructor");
		System.out.println("----------------------------");

	}
	StaticMeth(){
		this(2);
		System.out.println(a+" From 2nd Constructor");
		System.out.println("----------------------------");
	}
	public static void main(String[] args) {
		new StaticMeth();
	}
}
