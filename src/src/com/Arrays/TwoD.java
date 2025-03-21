package src.com.Arrays;

public class TwoD {
	public static void TwoDArray() {
		System.out.println("Printing using Nested-for loop");
		int[][] num = new int[2][3];
		num[0][0]=22;
		num[0][1]=23;
		num[0][2]=24;
		num[1][0]=12;
		num[1][1]=13;
		num[1][2]=14;
	
		System.out.println("Array length : "+num.length);
		for(int i=0;i<=1;i++) {
			for(int j=0;j<=2;j++) {
				System.out.println(num[i][j]);
			}
			System.out.println("----");
		}
	}
	public static void TwoDArray1() {
		System.out.println("Printing using Nested-for loop");
		int[][] num = new int[2][3];
		num[0][0]=22;
		num[0][1]=23;
		num[0][2]=24;
		num[1][0]=12;
		num[1][1]=13;
		num[1][2]=14;
		for(int[] D : num) {
			for(int Arr : D){
				System.out.println(Arr);
			}
			System.out.println("---------");
		}
	}
	public static void TwoDArray2() {
		System.out.println("2D in a single line using Nested-for loop");
		int[][] num = {{1,2,3,4},{5,6,7,8}};
		for(int[] D : num) {
			for(int Arr : D){
				System.out.println(Arr);
			}
			System.out.println("---------");
		}
	}
	public static void TwoDArray3() {
		System.out.println("using Random using Nested-for loop");
		int[][] num = new int[2][3];
		for(int i = 0;i<=1;i++) {
			for(int j = 0;j<=2;j++){
				num[i][j]=(int)(Math.random()*100);
				System.out.println(num[i][j]);
			}
			System.out.println("---------");
		}
	}
	
	public static void main(String[] args) {
		TwoDArray();
		TwoDArray1();
		TwoDArray2();
		TwoDArray3();
	}

}
