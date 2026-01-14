package org.javacollections;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class ArrayDeque1 {

	public static void main(String[] args) 
	{
		Queue<String> queue = new ArrayBlockingQueue<>(2);
		
		System.out.println(queue.offer("A"));
		System.out.println(queue.offer("B"));
		System.out.println(queue.offer("C")); //false (no exception)
	
		queue.add("C"); //IllegalStateException:
		
		System.out.println(queue);
		
		//add() throws exception throw when queue fill, where offere false
	}

}
