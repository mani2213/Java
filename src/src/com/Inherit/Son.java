package src.com.Inherit;

public class Son extends Father {
	int myMoney=500;
	public void myAsset() {
		System.out.println("My Stocks");
		System.out.println("--------------------------------------------------");

	}
	Son(int a){
		this.myMoney=Fmoney+a;
		System.out.println("Son Total Money : "+myMoney);
		System.out.println("--------------------------------------------------");

	}
	 Son() {
		 
		this(1,2);
		System.out.println("Son Constructor with no parameters");
		System.out.println("--------------------------------------------------");

	}
	 Son(int a,int b) {
		this(a);
		System.out.println("Addition : "+(a+b));
		System.out.println("--------------------------------------------------");

	}
	public static void main(String[] args) {
		Son obj = new Son();
		System.out.println(obj.Fmoney+" and "+obj.myMoney);		
		System.out.println("--------------------------------------------------");


		obj.myAsset();
		obj.GAsset();
		obj.FAsset();
		
	}

}
