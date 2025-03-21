package src.com.Inherit;

public class SimplifyQA extends Selenium {
	@Override
	public void Automate(String appName) {
		super.Automate("WhatsApp");  
		super.Automate(4,"Linux"); 
		    //super Method
	
		System.out.println("Testing using SQA for "+appName);
		System.out.println("We have some more functionalities in SQA");
		System.out.println("--------------------------------------------");

	}
	public void Automation(int times) {
		System.out.println("hello "+times);
		
	}
	public static void main(String[] args) {
		SimplifyQA Sl=new SimplifyQA();
		Sl.Automate("Instagram");
		Sl.Automation(3);
		

		
		
	}
}
