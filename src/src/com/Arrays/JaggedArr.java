package src.com.Arrays;

public class JaggedArr {
	public static void Jaggedarr1() {
		int[][] arr = new int[3][];
		arr[0] =new int [2];
		arr[1] =new int [3];
		arr[2] =new int [4];

		for(int i = 0 ;i<=2;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]= (int)(Math.random()*100);
				System.out.print(arr[i][j]+" ");
			}System.out.println();
		}
	}

	public static void Jaggedarr2() {
		int[][] arr = new int[3][];
		arr[0] =new int [2];
		arr[1] =new int [3];
		arr[2] =new int [4];

		arr[0][0]=21;
		arr[0][1]=22;

		arr[1][0]=31;
		arr[1][1]=32;
		arr[1][2]=33;

		arr[2][0]=41;
		arr[2][1]=42;
		arr[2][2]=43;
		arr[2][3]=44;

		for(int i = 0 ;i<=2;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

	public static void Jaggedarr3() {
		int[][] arr = new int[3][];
		arr[0] =new int [2];
		arr[1] =new int [3];
		arr[2] =new int [4];

		arr[0][0]=21;
		arr[0][1]=22;

		arr[1][0]=31;
		arr[1][1]=32;
		arr[1][2]=33;

		arr[2][0]=41;
		arr[2][1]=42;
		arr[2][2]=43;
		arr[2][3]=44;

		for(int[] SB : arr) {
			for(int a : SB) {
				System.out.print(a+" ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Jaggedarr1();
		System.out.println("------------------");
		Jaggedarr2();
		System.out.println("------------------");
		Jaggedarr3();
		System.out.println("------------------");



	}



}
