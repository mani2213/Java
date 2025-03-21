package src.com.Inherit;

public class Daughter extends Father {
	int Dmoney=300;
	public void DAsset() {
		System.out.println("Daughters 1 Acre Land");
		System.out.println("--------------------------------------------------");

	}
	Daughter(){
		super.GAsset();
		System.out.println(Dmoney);
	}
	Daughter(int a){
		this();
		this.Dmoney=a+Fmoney;
		System.out.println("Daughter Total Money : "+Dmoney);
		System.out.println("--------------------------------------------------");

	}
	
	public static void main(String[] args) {
		Daughter obj = new Daughter(300);
		System.out.println(obj.Gmoney+" and "+obj.Fmoney+" and "+obj.Dmoney);
		System.out.println("--------------------------------------------------");

//		obj.DAsset();
//		obj.FAsset();
//		obj.GAsset();
	}
}
