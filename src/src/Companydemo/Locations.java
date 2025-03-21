package src.Companydemo;

public class Locations {
	    static String continent = "Asia"; 
	    static String country = "India";  
	    private String state1;            
	    protected String state2;          
	    String name;   

	    public void trip1(String stateOne, String stateTwo,String Name2) {
	        state1 = stateOne; 
	        state2 = stateTwo;
	         name=Name2; 
	    }
	    public void trip2(String stateOne, String stateTwo,String Name1) {
	        state1 = stateOne; 
	        state2 = stateTwo;
	        name =Name1;
	    }
	    public void display() {
//	    	String name2=name;
//	    	System.out.println(name2);
	        System.out.println("Continent: " + continent);
	        System.out.println("Country: " + country);
	        System.out.println("Name: " + name);
	        System.out.println("State 1: " + state1);
	        System.out.println("State 2: " + state2);
	        System.out.println("----------------------------------");
	    }
	    public static void main(String[] args) {
	    	Locations tx = new Locations();  
	        tx.trip1("AP", "KA","Mani"); 

	        Locations mm = new Locations();  
	        mm.trip2("TN", "MH","Santhosh"); 

	        System.out.println("Displaying tx object details:");
	        tx.display();

	        System.out.println("Displaying mm object details:");
	        mm.display();
	    }
	}
