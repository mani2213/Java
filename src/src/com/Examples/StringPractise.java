package src.com.Examples;
import java.util.*;

public class StringPractise {
	public static void Str() {
		String name = "Mani";
		String S1 = "    Simplify";
		String name1 = new String("mani");
		String name2 = new String("Chellingi");
		String bio = "Hello How are you ? ";

		System.out.println("Using Equals String Method : "+name.equals(name1));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using EqualsIgnoreCase String Method : "+name.equalsIgnoreCase(name1));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using Contains String Method : "+S1.contains("i"));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using Concat String Method : "+name.concat(name1));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using StartsWith String Method : "+name.startsWith("M"));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using EndsWith String Method : "+name2.endsWith("i"));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using UpperCase String Method : "+name.toUpperCase()+" "+name2.toUpperCase());
		System.out.println("----------------------------------------------------------");

		System.out.println("Using LowerCase String Method : "+name1.toLowerCase());
		System.out.println("----------------------------------------------------------");

		char[] a = name1.toCharArray();
		//				System.out.println("By Using CharArray String Method : "+a);
		//		System.out.println("----------------------------------------------------------");
		System.out.println("Using Trim String Method : "+S1.trim());
		System.out.println("----------------------------------------------------------");

		System.out.println("Using Length String Method : "+S1.trim().length());
		System.out.println("----------------------------------------------------------");

		System.out.println("Using IndexOf String Method : "+S1.trim().indexOf("S"));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using LastIndexOf String Method : "+name1.lastIndexOf("i"));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using SubString String Method : "+S1.trim().substring(0,5));
		System.out.println("----------------------------------------------------------");

//		System.out.println("Using Split String Method : "+Arrays.toString(bio.split(" ")));
//		System.out.println("----------------------------------------------------------");
		String[] splittedv=bio.split(" ");
		//String pswd=splittedv[index_number];  //for to print using index values
		for(String val :splittedv ) {
			System.out.println(val);
		}
		System.out.println("----------------------------------------------------------");

	 

		System.out.println("Using CharAT String Method : "+bio.charAt(6));
		System.out.println("----------------------------------------------------------");

		System.out.println("Using Replace String Method : "+bio.replace("How","Who"));
		System.out.println("----------------------------------------------------------");


		int i = 1234;
		String S =String.valueOf(i);
		System.out.println("Converting Int to String : "+S);
		System.out.println("----------------------------------------------------------");


		String S2=new String("8008");
		System.out.println("Converting String to Int : "+Integer.valueOf(S2));
		System.out.println("----------------------------------------------------------");
		String B = "  ";
		System.out.println("Using Empty String Method : "+B.isEmpty());
		System.out.println("----------------------------------------------------------");


		System.out.println("Using Blank String Method : "+B.isBlank());
		System.out.println("----------------------------------------------------------");

		System.out.println("From String Buffer ");
		StringBuffer sb = new StringBuffer("Mani");
		String na = sb.toString();
		sb.append("AP");
		sb.insert(4," From ");
		System.out.println(sb.toString());
		// sb.reverse();
		//sb.deleteCharAt(1);
		sb.setLength(100);
		System.out.println("new length of the StringBuffer : "+ sb.length());
		System.out.println(sb);
		System.out.println("----------------------------------------------------------");

		System.out.println("String Building ");
		StringBuilder SB = new StringBuilder("Simplify3x");
		SB.append("Bcit");
		//String nm=	SB.insert(10," is in ").toString();
		//System.out.println(nm);
		//SB.delete(10, 13);
		//SB.replace(14, 16,"at");
		SB.insert(10," is in ");
		System.out.println(na);

		System.out.println(SB);
		System.out.println("----------------------------------------------------------");
		 
	}
	public static void main(String[] args) {
		Str();	
	}
}

