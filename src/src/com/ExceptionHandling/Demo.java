package src.com.ExceptionHandling;

public class Demo {
	public  void age(int n)  {
		//int a = 1/n;
		try {
			if (n<18){
				throw  new InvalidData("Not Eligible, Go get a life");

			}else {
				System.out.println("Eligible");
			}
		}
		catch(InvalidData e ) {
			System.out.println(e);
		}

	}
	public static void main(String[] args)  {
		Demo ne=new Demo();
		ne.age(17);
	}
}

