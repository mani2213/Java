package src.com.Arrays;

public class StringArray {

	public static void Array() {
		System.out.println("Assigning data and printing using for-each loop");
		String[] S = new String[4];
		S[0]="Mani";
		S[1]="S1790";
		S[2]="Simplify3x";
		S[3]="Bengaluru";

		for(String SB : S) {
			System.out.println(SB);
		}
		System.out.println("-----------------");
	}
	public static void Array1() {
		System.out.println("Printing using for-loop");
		String[] S = {"Mani","S1790","Simplify3x","BCIT"};
		for(int i = 0;i<S.length;i++) {
			System.out.println(S[i]);
		}
		System.out.println("-----------------");
	}
	public static void Array2() {
		System.out.println("Printing using for-each loop");
		String[] S = {"Mani","S1790","Hire3x","BCIT"};
		for(String SA : S) {
			System.out.println(SA);
		}
		System.out.println("-----------------");
	}
	public static void Array3() {
		int[][] arr = new int[2][];
		arr[0]=new int [2];
		arr[1]=new int [3];
		arr[0][0]=22;
		arr[0][1]=33;
		arr[1][0]=44;
		arr[1][1]=55;
		arr[1][2]=66;
//		for(int i=0;i<=2;i++)
//			for(int j=0;j<arr[i].length;j++) {
//				System.out.println(arr[i][j]);
//			}System.out.println();
		for(int[] aa:arr)
			for(int a:aa)
				System.out.println(a);
		
		
	}
	public static void main(String[] args) {
		Array();
		Array1();
		Array2();
		Array3();
	}
}
