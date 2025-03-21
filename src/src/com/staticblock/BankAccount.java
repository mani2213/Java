package src.com.staticblock;

public class BankAccount {
	static double intrestRate;
	String AccountHolder;
	double Balance;
	static {
		intrestRate = 3.5;
		//System.out.println("Intrest Rate : "+intrestrate);
		System.out.println("From Static Block");
		System.out.println("---------------------------------------");
	}
	{
		Balance = 1000;
		//System.out.println("Current Balance : "+Balance);
		System.out.println("From Instance Initialising Block");
	}
	BankAccount(String name){
		this.AccountHolder=name;
		//System.out.println("Account Holder Name from Constructor: "+name);
	}
	public void Display() {
		System.out.println("Account Holder Name : "+AccountHolder);
		System.out.println("Account Balance : "+Balance );
		System.out.println("Bank Intrest Rate : "+intrestRate+"%");
		System.out.println("---------------------------------------");
	}
	public static void main(String[] args) {
		BankAccount BA = new BankAccount("Manikanta");
		BA.Display();
		BankAccount BA1 = new BankAccount("Santhosh");
		BA1.Display();
	} 
}
