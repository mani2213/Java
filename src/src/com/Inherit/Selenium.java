package src.com.Inherit;

public class Selenium {
	public void Automate(String appName) {
		System.out.println("Testing using Selenium for "+appName);
		System.out.println("--------------------------------------------");
	}
	void Automate(int times,String Platform) {
		System.out.println("Testing done for "+times+" times in the "+Platform+" Environment");
		System.out.println("--------------------------------------------");

	}
	public void Automation(int times) {
		System.out.println("hello "+times);
	}

	public static void main(String[] args) {
		Selenium Sl=new Selenium();
		Sl.Automate("WhatsApp");
		Sl.Automate(4,"Windows");
		Sl.Automation(44);
	}

}
 