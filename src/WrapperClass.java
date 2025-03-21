
public class WrapperClass {
	public static void main(String[] args) {


		int a = 100;
		byte c = 4;
		String e="failed";
		String ab = Integer.toString(a);
		System.out.println(ab);
		StringBuffer buffer = new StringBuffer(ab);
		System.out.println(buffer.reverse());
		
		
		Integer b=a;
		Byte d = c;
		String g=e;
		System.out.println(b);
		System.out.println(d);
		System.out.println(g);

	}
}
