package org.polymorphism;

class PaymentService
{
	//UPI payment
	void pay(double amount, String upiID)
	{
		System.out.println("Paid Rs." + amount + " using UPI ID: " + upiID);
	}
	
	//Card payment
	void pay(double amount, long cardNo)
	{
		System.out.println("Paid Rs." + amount + " using Card Number: " + cardNo);
	}
	
	//Cash On Delivery
	void pay(double amount)
	{
		System.out.println("Paid Rs." + amount + " using Cash On Delivery");
	}
	
	//NetBanking
	void pay(double amount, String bankName, long accountNo)
	{
		System.out.println("Paid Rs." + amount + " to the account no: " + accountNo + "through the Bank: " + accountNo);
	}
	
}

public class MethodOverloadingExample2 
{

	public static void main(String[] args) 
	{
		PaymentService ps = new PaymentService();
		ps.pay(2500.00);
		ps.pay(25000, 7786765465l);
		ps.pay(2500, "monica134@icici");
		ps.pay(2500.50, "ICICI", 787878788789l);
		

	}

}
