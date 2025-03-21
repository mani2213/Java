package src.com.Abstraction;

public interface Gamingconsole {
	public abstract void Cpu();
	public abstract void Gpu();
	void Ram(int a);
	void Storage(int a);

	public static void Ramtype(String a) {
		System.out.println("Ram Type: "+a);
	}
	public static void Storagetype(String a) {
		System.out.println("Storage Type: "+a+" Drive");
	}
	public static void model(String a) {
		System.out.println("Model : "+a);
	}



}
