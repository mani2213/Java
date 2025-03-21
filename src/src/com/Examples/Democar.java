package src.com.Examples;
public class Democar {
	String Brand;
	String Model;
	int year;
	double speed;
	Democar(String b,String m,int y){
		Brand =b;
		Model=m;
		year=y;
		
	}
//	public void car(String carBrand,String carModel,int carYear) {
//		Brand=carBrand;
//		Model =carModel;
//		year = carYear;
//	}
	void accelerate(int a) {
		speed +=a;
		System.out.println("The "+Brand+" " +Model+" is accelerating at "+speed+"Kmph");
	}
	void breaking(int a) {
		speed -=a;
		System.out.println("The "+Brand+" "+Model+" is breaking and going at "+speed+"Kmph");
	}
	public static void main(String[] args) {
		Democar newcar=new Democar("Nissan","GTR",2020);
//		newcar.Brand="Nissan";
//		newcar.Model="GTR";
//		newcar.year=2020;
		newcar.accelerate(10);
		newcar.breaking(5);
	}
	

}
