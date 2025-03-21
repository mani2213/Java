package src.com.Constructors;

public class Trip {
//	String Boys;
//	String Girls;
	static String Guide;
	static String TripName;
	String School;
	Trip(String name1,String total){
		Guide=name1;
		TripName=total;
		this.School="Simplify Public";
	}
	public void TripPlan(int boys) {
		System.out.println("Trip with " +School+" school Boys");
		System.out.println("Total people count : "+boys);
		System.out.println("-------------------------------------------");
	}
	private void TripPlan(int boys,int girls) {
		System.out.println("Trip with "+School+" school boys and girls "+"(boys+girls)");
		System.out.println("Total people count : "+(boys+girls));
		System.out.println("-------------------------------------------");
	}
	void TripPlan(int boys,int girls,int Teachers) {
		System.out.println("Trip with "+School+" school boys, girls and faculty "+"(boys+girls+teachers)");
		System.out.println("Total people count : "+(boys+girls+Teachers));
		System.out.println("-------------------------------------------");
	}
	protected String TripPlan() {
		return Guide;
	}
	String TripPlan(String name) {
		return name;
	}
	
	public static void main(String[] args) {
		Trip obj = new Trip("Mukesh","Summer Field Trip");
		System.out.println("Name of the trip : "+obj.TripPlan(TripName));
		System.out.println("-------------------------------------------");
		obj.TripPlan( 15);
		obj.TripPlan( 15,12);
		obj.TripPlan( 15,12,6);
		System.out.println("Guide name : "+obj.TripPlan());
		System.out.println("-------------------------------------------");
		



	}
}
