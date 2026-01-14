package org.exceptionhandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileNotFOundException1 {

	public static void main(String[] args) 
	{
		try {
			FileReader fr = new FileReader("E:\\Data5.txt");
			System.out.println("File Read Successfully");
		} 
		catch (FileNotFoundException e) 
		{
			
			System.out.println(e);
			System.out.println("File Not Found");
		}

	}

}
