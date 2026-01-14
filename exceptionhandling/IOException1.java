package org.exceptionhandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class IOException1 {

	public static void main(String[] args) throws FileNotFoundException 
	{
		try 
		{
			FileReader fr = new FileReader("E:\\Data.txt");
			try 
			{
				
				System.out.println(fr.read());
			} 
			catch (IOException e) 
			{
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} 
		catch (FileNotFoundException e) 
		{
			
			e.printStackTrace();
		}
		
		FileReader fr = new FileReader("E:\\Data.txt");

	}

}
