package src.com.ExceptionHandling;


public class Bank {

	private double balance;
	public void Getbalance(double a) {
		balance=a;
		System.out.println("Balance: "+balance);
	}
	public void Deposit(double a) {
		try {
			if(a<=0) {
				throw new InvalidData("Cannot deposit less than 0, Go get a Job");
			}
			else {
				balance+=a;
				System.out.println("Balance : "+balance);
			}
		}
		catch(InvalidData e) {
			System.out.println(e);
		}
	}
	public void Withdraw(int a) {
		try {
			if(a>balance) {
				throw new InvalidData("Cannot Withdrawn, Go get a Job");
			}
			else if(a<0){
				
				throw new InvalidData("Cannot Withdrawn, Enter number greater than 0");
			}
			else {
				balance-=a;
				System.out.println("Withdrawn Amount : "+a);
			}
		}
		catch(InvalidData e) {
			System.out.println(e);
		}
	}
	public  void Current() {
		System.out.println("Current Balance : " +balance);
	}
	public static void main(String[] args) {
		Bank obj = new Bank();
		obj.Getbalance(15000);
		obj.Deposit(10);
		obj.Withdraw(10);
		obj.Current();
	}
}
