package src.com.ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Files {
	public static void Filehand() throws  FileNotFoundException,IOException {

		FileReader file = new FileReader("LOGIN PAGE.txt");
		file.read();
		file.close();
	}
	public static void Filehand1() throws  FileNotFoundException,IOException {
		FileReader file = new FileReader("C:/Users/chell/Desktop/LOGIN PAGE.txt");
		file.read();
		System.out.println(file);
	}

	public static void main(String[] args)  {
		try {
			Filehand();
		} 
		catch (IOException e) {
			System.out.println("<File Not found> Dumb fellow "+e);			
		}
		finally {
			System.out.println("Finally block");
		}
		try {
			Filehand1();
		} catch (IOException e) {
			System.out.println("Not found "+e);			
		}
	}
}
