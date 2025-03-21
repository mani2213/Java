package src.exampleprograms;

public class Company {
	
	    static String state = "ap";
	    String email;
	    String sslcmarks;
	    
	    
	    public static void malthesh(Company details){
	        System.out.println(details.email);
	        System.out.println(details.sslcmarks);
	        System.out.println("-------------------");
	          
	    }
	    public void add()
	    {
	     int a =100;
	     int b=200;
	     int c= a+b;
	     System.out.println(c);
	     //System.out.println(Company.state);
	    }
	    public static void main(String[] args){
	    
	    Company  mani = new Company();
	    mani.email="mani@123";
	    mani.sslcmarks="97";
	    Company.malthesh(mani);

	    
	    Company asha = new Company();
	    asha.email="asha@1223";
	    asha.sslcmarks="91";

	    Company.malthesh(asha);
	    
	   // System.out.println(Company.state);
	    mani.add();
	    }
	}
	   


