package src.com.Abstraction;

public class Gamingconsole2 implements Gamingconsole,Steamconnect{
	@Override
	public void Cpu() {

		System.out.println("CPU: 8-core AMD x86-64 Jaguar");		
	}
	@Override
	public void Gpu() {
		System.out.println("GPU: 1.84 TFLOPS AMD GCN");
	}
	@Override
	public void Ram(int a) {
		System.out.println("RAM: "+a+" GB");
	}
	@Override
	public void Storage(int a) {
		System.out.println("Storage: "+a+" GB");		
	}
	public static void main(String[] args) {
		Gamingconsole.model("PS4");
		Gamingconsole2 obj = new Gamingconsole2();
		obj.Cpu();
		obj.Gpu();
		obj.Ram(8);
		obj.Storage(500);
		Gamingconsole.Ramtype("GDDR5");
		Gamingconsole.Storagetype("HDD");
		Steamconnect.Connect();
	}
}