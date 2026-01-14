package org.hierarchical;

public class Notification //Parent Class
{
	void validateReceiver(String receiver)
	{
		System.out.println("Validation Receiver: " + receiver);
	}
	
	void send(String message)
	{
		System.out.println("Sending: " + message);
	}
}
