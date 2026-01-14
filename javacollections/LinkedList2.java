package org.javacollections;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedList2 {

	public static void main(String[] args) 
	{
		Queue<String> printQueue = new LinkedList<>();
		
		printQueue.offer("Resume.pdf");
		printQueue.offer("Invoice.docx");
		printQueue.offer("Report.xlsx");
		
		
		System.out.println(printQueue);
		
		while(!printQueue.isEmpty())
		{
			String job = printQueue.poll();
			System.out.println("Printing: "+ job);
		}

	}

}
