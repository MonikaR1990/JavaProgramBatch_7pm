package org.javacollections;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueue1 {

	public static void main(String[] args) 
	{
		Queue<Integer> pq = new PriorityQueue<>(6);
		
		pq.add(30);
		pq.add(20);
		pq.add(40);
		pq.add(10);
		pq.add(20);
		pq.offer(45);
		pq.add(35);
		pq.add(55);
		
		
		//pq.add(null);
		
		System.out.println(pq); //natural order
		
		System.out.println(pq.poll()); 
		
		System.out.println(pq);

	}

}
