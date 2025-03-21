package src.exampleprograms;
import java.util.Scanner;
public class Scan {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("The first name : ");
	    String Fname= scanner.nextLine();
	    System.out.println("The Last name : ");
	    String Lname= scanner.nextLine();
	    String FullName = Fname+" "+Lname;
	    System.out.println(FullName.toUpperCase());
	    System.out.println(FullName.toLowerCase());
	    System.out.println("Lenght of name: "+FullName.length());

	    

	   // System.out.println("full name : "+Fname +" "+ Lname.toUpperCase());
	}
}