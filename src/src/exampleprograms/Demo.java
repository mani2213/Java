package src.exampleprograms;

import java.util.Scanner;
public class Demo {

	public static void main(String[] args) {
		
		/*
		Scanner new1 = new Scanner(System.in);
		System.out.print("Enter Name: ");
		String a = new1.nextLine(); 
		*/
		
		/*
		int x =5;
		x >>=3;                        //right shift operation
		System.out.println(x);      
		*/
		
		/*
		int a = 10;
		a <<= 3;                      //left shift operation
		System.out.print(a); 
		*/
		
		/*
		int value1 = 7;
	    int result = ~value1;         //Bitwise Not
		System.out.print(result); 
		*/

		/*
		String Fname= "Manikanta";
		String Lname = "Chellingi";
		System.out.println(Fname.toUpperCase()+" "+Lname.toUpperCase());
		System.out.print(Fname.concat(Lname).length());
		*/
		
		/*
		int a =10;
		double b = a;      //implict >> int to double
		System.out.print(b);
		*/
		
		/*
		double a = 10.25;
		int b = (int)a;     // explict >> double to int
		System.out.print(b);
		*/
		
		/*
		int a= 10;
		int b= 20;
		int c= 30;
		//int result =Math.max((Math.max(a, b)), c);
		int result =Math.min((Math.min(a, b)), c);
		System.out.print(result);
		*/
		
		/*
		int myAge = 25;
		int votingAge = 18;
		System.out.println(myAge >= votingAge);
		*/
		
		/*
		Scanner age = new Scanner(System.in);
		System.out.println("Enter Age: ");
		int a = age.nextInt();
		if(a>=18) {
			System.out.println("Person can vote vote");
		}
		else {
			System.out.println("Person is a minor and cannot vote");
		}
		*/
		
		/*
		Scanner num = new Scanner(System.in);
		System.out.println("Enter the Day Number: ");
		int day = num.nextInt();
		switch(day) {
			case 1:                                //switch() conditional statement
				System.out.println("Sunday");
				break;
			case 2:
				System.out.println("Monday");
				break;
			case 3:
				System.out.println("Tuesday");
				break;
			case 4:
				System.out.println("Wednesday");
				break;
			case 5:
				System.out.println("Thursday");
				break;
			case 6:
				System.out.println("Friday");
				break;
			case 7:
				System.out.println("Saturday");
				break;
		}
		*/
		
		
		Scanner num = new Scanner(System.in);
		System.out.println("Enter the Age: ");
		int Age = num.nextInt();                      //Short-Hand if-else
		String B = (Age >= 18) ? "Adult,Eligible for to vote" : "Minor,Cannot vote";
		System.out.println(B);
		
		/*
		int i = 2;
		while (i == 2) {
		  System.out.println("Oops");
		} */
		
		/*
		for(int i =1;i<=5;i++) {
			for(int j =i;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		*/
		
		/*
		aa:for(int i =1;i<=5;i++) {
			System.out.println(i);
			bb:for(int j =1;j<=5;j++) {
				System.out.println(j);
				if(i==2)
					continue aa;
			}
		}
        */
		
		/*
		aa: for (int i = 1; i <= 3; i++) {
			  System.out.println("Outer: " + i); // Executes 3 times
			  // Inner loop
			bb:  for (int j = 1; j <= 3; j++) {
			    System.out.println(" Inner: " + j); // Executes 6 times (2 * 3)
			    if(j==2)
			    continue aa;
			  }
			} 
			*/
		
		

		
		
		
	}
}