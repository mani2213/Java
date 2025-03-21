
public class Demo {
	public static void perfectNum(int num) {
		int sum=0;
		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				sum += i;
			}
		}   
System.out.println(num+(sum == num?" is Perfect Number":" is not a Perfect Number"));
	}

	public static void CurrentBill(int units) {
		int bill=0;
		if(units<=50) {
			bill=units*2;
		}
		else if(units<=100) {
			bill=(50*2)+((units-50)*3);
		}
		else if(units<=200) {
			bill=(50*2)+(50*3)+((units-100)*5);
		}
		else {
			bill=(50*2)+(50*3)+(100*5)+((units-200)*7);
		}
		System.out.println("The total current bill : "+bill);
	}
	public static void main(String[] args) {
		perfectNum(28);
//		CurrentBill(700);
	}

}
