package org.hierarchical;

public class SMSNotification extends Notification //Child 2
{
	void smsNotification(String message, String mobile)
	{
		validateReceiver(mobile);
		send(message);
		System.out.println("SMS send to " + mobile + " : " + message);
		
	}
}
