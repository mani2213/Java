package src.com.staticblock;

public class OnlyStatic {
	static String name;
	static float version;

	static {         //static block
		name="Instagram";
		version=22.4f;
		System.out.println("Static method is intilialised");
	}
	public void Application() {
		System.out.println("Application Name : "+name);
		System.out.println("Version : "+version);
	}
	public static void main(String[] args) {
		OnlyStatic OS=new OnlyStatic();
		OS.Application();
	}
}
