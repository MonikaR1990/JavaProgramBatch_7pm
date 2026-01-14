package org.hierarchical;

public class CommanNotification 
{

	public static void main(String[] args) 
	{
	
		
		SMSNotification sm = new SMSNotification();
		sm.smsNotification("Your order is delivered " , "8978798783");
		
		EmailNotification em = new EmailNotification();
		em.sendEmail("Your order is dispatched", "abc@gmail.com");
		
		DeviceNotification dn = new DeviceNotification();
		dn.pushNotification("Your are logged in another syste - confirm ", "Device#123");
		
		
	}

}
