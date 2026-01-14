package org.filehandlingdemo;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandling1 
{

	public static void main(String[] args) throws IOException 
	{
		//Types File
		//1. Text File - Human can read - Charcters (plain text)
			 //notepad - .txt
			 //.csv 
			 //.html
			 //.xml
			 //.json
			 //.log
			
			
		//2. Binary File - Human cannot be read
		
			//Data stored in Binary format(0's and 1's)
		
		//.pdf
		//.docx -ms word
		//.xlsx - ms excel
		//.xls - ms excel
		//.jpg
		//.png
		//.mp3 & mp4
		//.exe
		//.class 
		
		
		File f = new File("E:\\Sample.txt"); //File Create
		
		if(f.createNewFile())
		{
			System.out.println("File Created Successfully");
		}
		else
		{
			System.out.println("File already existed");
		}
		
		FileWriter writer = new FileWriter("E:\\Sample.txt"); //FileWriter --> For Write
		writer.write("Hello World Java File Handling\n");
		writer.write("Java is Unique language");
		writer.close();
		
		FileReader reader = new FileReader("E:\\Sample.txt");
		
		int ch;
		
		while((ch = reader.read())!=-1)
		{
			System.out.print((char)ch);  //(char(101))
		}
		
		reader.close();
		
		
		
		

	}

}
