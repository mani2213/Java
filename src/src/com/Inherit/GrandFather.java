package src.com.Inherit;

public class GrandFather {
	int Gmoney=3000;
	GrandFather(){
		this(3000);
		System.out.println("Grandfathers 10 Acres Land from a constructor");
		System.out.println("--------------------------------------------------");
	}
	GrandFather(int a){
		this.Gmoney=a;
		System.out.println("GrandFather Total Money : "+Gmoney);
		System.out.println("--------------------------------------------------");
	}
	public void GAsset() {
		System.out.println("Grandfathers 10 Acres Land from a method");
		System.out.println("--------------------------------------------------");
	}
	public static void main(String[] args) {
		GrandFather nr=new GrandFather();
		nr.GAsset();
	}
}
