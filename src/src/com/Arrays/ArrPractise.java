package src.com.Arrays;
import java.util.Random;
public class ArrPractise {
	public static void Arr() {
		System.out.println("Using random");
		int[] id= new int[4];
		for (int i =0;i<=3;i++) {
			id[i]=(int) (Math.random()*100);
			System.out.println(id[i]);
		}
		System.out.println("----");
	}
	public static void Arr1() {
		System.out.println("Assigning values and printing using For-each loop");
		int[] id= new int[4];
		id[0]=22;
		id[1]=25;
		id[2]=29;
		id[3]=35;
		for(int Arrays : id) {
			System.out.println(Arrays);
		}
		System.out.println("----");
	}
	public static void Arr2() {
		System.out.println("Printing values by using For-loop ");
		int[] id= new int[4];
		id[0]=2;
		id[1]=5;
		id[2]=9;
		id[3]=3;
		for(int i=0;i<=3;i++ ) {
			System.out.println(id[i]);
		}
		System.out.println("----");
	}
	public static void Arr3() {
		System.out.println("Assigning directly & Printing values by using For-loop ");
		int[] id= {2,4,6,8};
		for(int i=0;i<=3;i++ ) {
			System.out.println(id[i]);
		}
		System.out.println("----");
	}
	
	public static String generateRandomString(int length) {
		String alphabets="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz@$&1234567890";
		StringBuffer result= new StringBuffer();
		for(int i=0; i<length; i++) {
			Random rr= new Random();
			int randomIndex = rr.nextInt(alphabets.length());
			result.append(alphabets.charAt(randomIndex));	
		}
		return result.toString();
	}
	
	public static void main(String[] args) {
		Arr();
		Arr1();
		Arr2();
		Arr3();
		System.out.println(generateRandomString(6));
	}
}
