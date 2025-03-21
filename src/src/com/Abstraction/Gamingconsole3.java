package src.com.Abstraction;

public class Gamingconsole3 implements Gamingconsole,Steamconnect{
	@Override
	public void Cpu() {

		System.out.println("CPU: 8-core AMD Zen 2 (3.5 GHz)");		
	}
	@Override
	public void Gpu() {
		System.out.println("GPU: 0.28 TFLOPS, RDNA 2 architecture");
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
		Gamingconsole.model("PS5");
		Gamingconsole3 obj = new Gamingconsole3();
		obj.Cpu();
		obj.Gpu();
		obj.Ram(16);
		obj.Storage(825);
		Gamingconsole.Ramtype("GDDR6");
		Gamingconsole.Storagetype("SSD");
		Steamconnect.Connect();
	}
}
