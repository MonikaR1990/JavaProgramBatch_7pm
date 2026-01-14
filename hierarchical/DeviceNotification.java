package org.hierarchical;

public class DeviceNotification extends Notification //Child 3
{
	void pushNotification(String message, String deviceID)
	{
		validateReceiver(deviceID);
		send(message);
		System.out.println("Push Notification send to: " + deviceID + ": " + message);
	}
}
