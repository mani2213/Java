package src.com.ExceptionHandling;

public class Sample {

private double balance;
public void Getbalance(double a) {
balance=a;
	System.out.println("Balance: "+balance);

}
public void Deposit(double d) {
	if(d>0) {
		balance+=d;
		System.out.println(balance);
	}
	else {
		System.out.println("Cannot Deposit");
	}
}
public void Withdraw(int c) {
	try {
		if(c>balance) {
			throw new InvalidData("Cannot Withdrawn fu");
		}
		else {
			balance-=c;
			System.out.println(balance+" : Withdrawn successfull ");
		}
	}
	catch(InvalidData e) {
		System.out.println(e);
	}
}
public static void main(String[] args) {
	Sample obj = new Sample();
	obj.Getbalance(15000);
	obj.Deposit(500);
	obj.Withdraw(1000000);
	
}
}
