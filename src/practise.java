import java.io.File;

public class practise {
	
	static String cName="Simplify3x";
	String name;
	String empID;
	String Place;
	
	
	public static void malatesh(practise details) {
		System.out.println(cName);
		System.out.println(details.name);
		System.out.println(details.empID);
		System.out.println(details.Place);
	}
	public void ShorthandIf() {
		int a=20;
		String b=(a<=30) ? "valid" : "not valid";
		System.out.println(b);
	}
	public static void Switchpractise() {
		int a=10;
		switch(a) {
		case 30 ->System.out.println(true);
			
		case 20->System.out.println(false);
			
		default->System.out.println("switch is done");
			
		}
			
	}
	
	
	public void PalindromeInt(int num) {
		int reversed=0,temp=num;
		while(temp>0) {
			int digits = temp%10;
			reversed = reversed*10+digits;
			temp/=10;
		}
		System.out.println(num+(num==reversed?" is a palindrome":" is not a palindrome"));
    }
	    
	
	public void ReverseString(String rev) {
		String res =new StringBuffer(rev).reverse().toString();
		System.out.println(res);
	}
	
	
	public void ReverseString(int rev) {
		String num = Integer.toString(rev);
		String res =new StringBuffer(num).reverse().toString();
		System.out.println(res);
	}
	
	public void Palindrome(String str) {
		String rev=new StringBuffer(str).reverse().toString();
		System.out.println(rev);

		if(str.equals(rev)) {
			System.out.println(str +" is Palindrome");
		}
		else
			System.out.println(str +" is not Palindrome");
	}
	
	public static void PrimeNum(int num) {
		boolean isPrime=num>1;
		for(int i = 2;i<=num/2;i++)
			if(num%i==0) {
				isPrime=false;
				break;
			}System.out.println(num+(isPrime? " is prime":" is not a prime"));
	}
	
	public static void Factorial(int i) {
		int fact=1, temp=i;
//		for(int i = 1;i<=num;i++)
		while(i>0) {
			fact*=i;
			i--;
		}
		System.out.println(temp +" factorial : "+fact);

	}
	
	public static void Fibonacci(int n) {
		int first=0,second=1;
		System.out.println("Fibonacci Series of "+first +" and "+second);
		for(int i =2;i<n;i++) {
			int next =first+second;
			System.out.print(first+ " , ");
			first=second;
			second=next;
		}
	}
	
	public static void ArmStrong(int num) {
		int sum=0,temp=num;
		while(temp>0) {
			int digit = temp%10;
			sum+=Math.pow(digit, 3);
			temp/=10;
		}
		System.out.println(num+(sum==num?" is a armstrong":" is not a armstrong"));
	}
	
	public static void DigitsCount(int num) {
		int count=0;
		while(num>0) {
			count++;
			num/=10;
		}
		System.out.println("Count: " +count);
	}
	
	public static void Sum(int num) {
		int sum=0;
		while(num>0) {
			sum+=num%10;
			num/=10;
			}
		System.out.println(sum);
	}
	
	public static void Patterns() {
		int n = 5;
		for (int i=0;i<=n;i++) {
			for(int j=0;j<=n-i;j++) {
				System.out.print("*");
			}System.out.println();
		}
	}
	
	public static void Pyramid() {
		int rows = 5;
		for (int i = 1; i <= rows; i++) {
			// Print spaces
			for (int j = rows - i; j > 0; j--) {
				System.out.print(" ");
			}
			// Print stars
			for (int k = 1; k <= (2 * i - 1); k++) {
				System.out.print("*");
			}
			// Move to next line
			System.out.println();
		}
	}
	public static void Square() {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <=n; j++) {
				if(i==1||i==n||j==1||j==n) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}System.out.println();
			
		}
	}
	public static void MANI() {
		int height = 7; // Height of the letters

        // Iterate over each row
        for (int i = 0; i < height; i++) {
            printM(i, height);
            System.out.print("  "); // Space between letters
            printA(i, height);
            System.out.print("  "); // Space between letters
            printN(i, height);
            System.out.print("  "); // Space between letters
            printI(i, height);
            System.out.println(); // Move to the next line after printing one row of all letters
        }
    }

    // Method to print the 'M' pattern
    public static void printM(int row, int height) {
        System.out.print("*");
        for (int j = 0; j <= height; j++) {
            if (j == row || j == height - row - 1) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        System.out.print("*");
    }

    // Method to print the 'A' pattern
    public static void printA(int row, int height) {
        for (int j = 0; j <= height; j++) {
            if ((j == height - row || j == height + row) && row <= height / 2) {
                System.out.print("*");
            } else if (row > height / 2 && (j == 0 || j == height)) {
                System.out.print("*");
            } else if (row == height / 2) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
    }

    // Method to print the 'N' pattern
    public static void printN(int row, int height) {
        System.out.print("*");
        for (int j = 0; j < height; j++) {
            if (j == row) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        System.out.print("*");
    }

    // Method to print the 'I' pattern
    public static void printI(int row, int height) {
        if (row == 0 || row == height - 1) {
            for (int j = 0; j < height; j++) {
                System.out.print("*");
            }
        } else {
            for (int j = 0; j < height / 2; j++) {
                System.out.print(" ");
            }
            System.out.print("*");
        }
    }
	
	public static void main(String[] args) {
		practise mani = new practise();
//		mani.name="Manikanta";
//		mani.empID="S1790";
//		mani.Place="Banglore";
//		malatesh(mani);		
//		mani.ShorthandIf();
//		Switchpractise();

//		mani.PalindromeInt(121);
//		mani.ReverseString("mani");
//		mani.ReverseString(123);
//		mani.Palindrome("MADAM");
//		PrimeNum(13);
//		Factorial(5);
//		Fibonacci(10);
//		ArmStrong(153);
//		DigitsCount(11230);
//		Sum(123);
//		Patterns();
//		Pyramid();
//		Square();
		MANI();
	}

}
