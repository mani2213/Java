package src.exampleprograms;
import java.util.Scanner;
public class Methodclass {
	/*
	static void method(String name,int age) {
		System.out.println(name+" age is "+age);
	}
	public static void main(String[]args) {
		method("Mani",22);
		method("vijay",21);
		method("santosh",24);
	}
	 */

	/*
	static void age(String name,int age) {
		if (age>=18)
			System.out.println(name+" is eligible to vote");
		else
			System.out.println(name+" is not eligible to vote");
	}
public static void main(String[]args) {
	age("Mani",22);
	age("Santosh",17);

}
	 */
	/*
	public int add(int x) {

		return x*5;
	}
	public static void main(String[]args) {
		Methodclass ne = new Methodclass();
		//ne.add(5);
		System.out.println(ne.add(5));
	}
	 */
	static int currentBalance = 1000;
	public static void greetCustomer() {
		System.out.println("Hello, Welcome");
	}
	public void deposit(int amount) {
		Scanner ne = new Scanner(System.in);
		System.out.print("Enter the Deposit Amount: ");
		amount = ne.nextInt();
		currentBalance = currentBalance + amount;
		System.out.println(amount+" is Credited to your account");
	}
	public static void withDrawl(int amount) {
		Scanner ne1 =new Scanner(System.in);
		System.out.print("Enter the Withdraw Amount: ");
		amount = ne1.nextInt();
		if(currentBalance>=amount) {
			currentBalance= currentBalance-amount;
			System.out.println(amount+" is Debited from your account");
		}
		else
			System.out.println("Insufficient balance,Cannot Withdrawn Current Balance : "+currentBalance);
	}
	public void currentBalance() {
		System.out.println("Current Balance : "+currentBalance);
	}
	public static void main(String[] args) {
		greetCustomer();
		Methodclass methodclass =new Methodclass();
		System.out.println("Current Balance : "+currentBalance);
		methodclass.deposit(1500);
		System.out.println("Current Balance : "+currentBalance);
		withDrawl(20000);
		methodclass.currentBalance();
	}





}
