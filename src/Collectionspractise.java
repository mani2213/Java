import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Stack;
import java.util.TreeSet;
import java.util.Vector;

public class Collectionspractise {
	public static <T> void main(String[] args) {
		Collectionspractise cs= new Collectionspractise();
		Object ji=cs.getClass();
		String cn=	ji.toString();

		ArrayList<String> arr = new ArrayList<String>();
		System.out.println("------ArrayList--------");

		arr.add("man");
		arr.add(0,"men");
		arr.addFirst("hello");
		arr.addLast("Bye");
		arr.add(null);
		boolean a = arr.contains("hello");
		String a1=arr.get(2);
		//arr.remove(0);
		System.out.println(arr);
		System.out.println(a);
		System.out.println(a1);
		System.out.println("-------------------");



		LinkedList<String> arr1=new LinkedList<String>(arr);
		System.out.println("------LinkedList--------");
		arr1.add("Hi man");
		arr1.peek();
		arr1.poll();
		arr1.remove(3);
		//arr1.removeAll(arr);
		System.out.println(arr1);
		System.out.println("-------------------");


		Vector<Integer> arr2 = new Vector<>();
		System.out.println("-----Vector--------");

		arr2.add(22);
		arr2.add(33);
		System.out.println(arr2);
		System.out.println("-------------------");

		
		Stack<Integer> stack = new Stack<>();
		System.out.println("-----Stack--------");
		stack.add(200);
		stack.add(300);
		stack.push(20);
		stack.pop();
		System.out.println(stack);
		

		PriorityQueue<String> arr3 = new PriorityQueue<String>();
		System.out.println("-----PriorityQueue--------");

		arr3.addAll(arr1);	
		System.out.println(arr3.peek());
		System.out.println(arr3);
		System.out.println("-------------");






		ArrayDeque<Integer> arr4 = new ArrayDeque<>(arr2);
		System.out.println("-----ArrayDeque--------");

		arr4.peekFirst();
		arr4.add(44);

		System.out.println(arr4);

		System.out.println("-------------");




		Set<String> has= new HashSet<String>();
		System.out.println("-----HashSet--------");

		has.add("hia");
		has.add("hello");
		has.add("poi");
		has.add("apple");
		has.add(null);
		has.add(null);
		has.add("poi");
		System.out.println(has);
		System.out.println("-------------");

		Set<String> lin=new LinkedHashSet<String>();
		System.out.println("-----LinkedHashSet--------");

		lin.add("hi");
		lin.add("Hello");
		lin.add("Hie");
		lin.add("App");
		lin.add("hi");
		lin.add(null);
		lin.add(null);


		System.out.println(lin.contains("hi"));
		System.out.println(lin.size());
		System.out.println(lin);
		for(String Element:lin) {
			System.out.println("Elements: "+Element);
		}
		System.out.println("-------------");


		Set<String> le= new TreeSet<String>();
		System.out.println("-----TreeSet--------");
		le.add("helo");
		le.add("Hello");
		le.add("Hello");
		le.add("Application");
		//le.add(null);
		System.out.println(le);

		System.out.println("-------------");

		HashMap<String, String>  hm= new HashMap<String, String>();
		System.out.println("-----HashMap--------");

		hm.put("Name", "Mahesh");
		hm.put("empid", "S1796");
		hm.put("Email", "mahi@123");
		hm.put("Name", "Mahi");
		hm.put(null, "hai");
		hm.put(null, "Hallo");
		System.out.println("Name is: "+hm.get("Name"));
		System.out.println(hm);
		System.out.println("-------------");

		Set<String>	keyse=hm.keySet();
		System.out.println(keyse);
		System.out.println(hm.values());
		hm.compute("jiu", (key,value)->"Hai");
		hm.computeIfAbsent("Email", key->"newrt");
		hm.computeIfPresent("Email", (key,value)->value+"90kjh");
		System.out.println("-------------");
 
Map<String,String> ma = new HashMap<String, String>();
ma.put("Name", "Mani");
ma.put("Empid", "S1790");
ma.put("Place", "Bnglr");
ma.put("Value", "0");
ma.compute("new",(key,value)->"Welcome");
ma.computeIfPresent("Value", (key,value)->"12");
System.out.println(ma);



	}
}
