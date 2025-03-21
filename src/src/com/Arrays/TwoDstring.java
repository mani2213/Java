package src.com.Arrays;

public class TwoDstring {
	public static void TwoString() {
		System.out.println("Declaring & calling with Nested for-each loop");
		String[][] names= {{"Mani","Aditi"}};
		for(int i=0;i<names.length;i++) {
			for(int j=0;j<=names.length;j++)
				System.out.println(names[i][j]);
		}System.out.println("-----------");
	}
	public static void TwoString1() {
		System.out.println("Initialising & Calling with Nested for-each loop");
		String[][] names= new String[2][2];
		names[0][0]="Manikanta";
		names[0][1]="Aditi";
		names[1][0]="Ramya";
		names[1][1]="Surya";
		for(String[] frnds : names) {
			for(String batch :frnds) {
				System.out.println(batch);
			}System.out.println("-----------");
		}
	}
	public static void TwoString2() {
		System.out.println("Initialising & Calling with Nested for-loop");
		String[][] names= new String[2][2];
		names[0][0]="Manikanta";
		names[0][1]="Aditi";
		names[1][0]="Ramya";
		names[1][1]="Surya";
		for(int i=0;i<names.length;i++) {
			for(int j=0;j<names.length;j++)
				System.out.println(names[i][j]);
		}System.out.println("-----------");
	}
	
	public static void main(String[] args) {
		TwoString();
		TwoString1();
		TwoString2();
	}
}
