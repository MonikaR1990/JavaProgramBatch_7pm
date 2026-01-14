package org.javacollections;

import java.util.Deque;
import java.util.LinkedList;

public class PlayList_Deque {

	public static void main(String[] args) 
	{
		Deque<String> playList = new LinkedList<>();
		
		playList.addLast("Song A");
		playList.addLast("Song B");
		playList.addLast("Song C");
		
		System.out.println("Now Playing: " + playList.peekFirst());  //Song A
		
		System.out.println("Next Song: " + playList.pollFirst()); //Song A
		
		System.out.println(playList);

		
	}

}
