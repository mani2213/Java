package src.com.ExceptionHandling;

public class Demo1 {
	public static void main(String[] args) {
		
		try {
			int[] arr = {1,2,3,4};
			System.out.println(arr[9]);
			int result = 10 / 0; 
		}
		catch(ArithmeticException  e) {
			System.out.println("Error "+e);
		}
		catch(ArrayIndexOutOfBoundsException  e) {
			System.out.println("Array index is out of boundry "+e);
		}
		
	}
}
