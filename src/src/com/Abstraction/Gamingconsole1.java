package src.com.Abstraction;

public class Gamingconsole1 implements Gamingconsole,Steamconnect{
	
	@Override
	public void Cpu() {
		
		System.out.println("CPU: Cell Broadband Engine, a 3.2 GHz processor");		
	}
	@Override
	public void Gpu() {
		System.out.println("GPU: Nvidia RSX 'Reality Synthesizer");
	}
	@Override
	public void Ram(int a) {
		System.out.println("RAM: "+a+" MB");
	}
	@Override
	public void Storage(int a) {
		System.out.println("Storage: "+a+" GB");		
	}
	public static void main(String[] args) {
		Gamingconsole.model("PS3");
		Gamingconsole1 obj = new Gamingconsole1();
		obj.Cpu();
		obj.Gpu();
		obj.Ram(256);
		obj.Storage(160);
		Gamingconsole.Ramtype("GDDR3");
		Gamingconsole.Storagetype("HDD");
		Steamconnect.notConnect();

		
	}

}
