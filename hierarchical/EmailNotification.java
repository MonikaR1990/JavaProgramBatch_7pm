package org.hierarchical;

public class EmailNotification extends Notification //Child 1
{
	void sendEmail(String message, String email)
	{
		validateReceiver(email);
		send(message);
		System.out.println("Email send to " + email + " : " + message);
	}
}
