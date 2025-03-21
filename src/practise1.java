import src.com.ExceptionHandling.InvalidData;

public class practise1 {
	String name;
	String place;

	practise1(){
		this("mani","ap");
		this.name="Mani";
		this.place="AP";
		System.out.println(name);
		System.out.println(place);
	}
	practise1(String name ,String pl){
		this("Vijay",22);
		this.name=name;
		this.place=pl;
		System.out.println(name);
		System.out.println(pl);
	}
	
	practise1(String name,int a){
		this(22,33);
		System.out.println(name);
		System.out.println(a);
	}
	
	practise1(int name,int a ){
		System.out.println(name);
		System.out.println(a+" its A");
		int i=10;
		String aa = String.valueOf(i);
		System.out.println(aa);
	}
	
	public static void Throws() {
		try {
			 int i =10;
			 if(i<=10) {
				 throw new InvalidData("Custom Exception");
			 }
			 else
				 System.out.println("Hi");
		}catch (Exception e) {
			System.out.println(e);		}
	}
	public static void main(String[] args) {
		new practise1();
		Throws();
	}
}


