package src.com.Inherit;

class Father extends GrandFather {
	 int Fmoney= 1000;
	
	Father() {
		this(1000);	
		System.out.println("Father assets from a nonp constructor");
		System.out.println("--------------------------------------------------");

	}
	Father(int a){
		this(a,a);
		this.Fmoney=Gmoney+a;
		System.out.println("Father Total Money :pwop "+Fmoney);
		System.out.println("--------------------------------------------------");
	}
	
	Father(int a,int b) {
		System.out.println("From Father class Addition pwtp : "+(a+b));
		System.out.println("--------------------------------------------------");

	}
	void FAsset() {
		super.GAsset();          //super Method
		
		System.out.println("Father assets from a method");
		System.out.println("--------------------------------------------------");
		System.out.println("Grand father money using super keyword "+super.Gmoney);

	}
	public static void main(String[] args) {
		Father ne=new Father();
		System.out.println(ne.Gmoney+" and Updated Father Money "+ne.Fmoney);
		ne.GAsset();
		ne.FAsset();
		
		
	}
}

