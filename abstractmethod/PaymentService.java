package org.abstractmethod;

abstract class Payment
{
	abstract void pay(double amount);
	
	public void validateAmount(double amount) //concrete method
	{
		if(amount<=0)
		{
			System.out.println("Invalid Amount");
		}
		
	}
	
	
}

class UpiPayment extends Payment
{

	@Override
	void pay(double amount) 
	{
		validateAmount(amount);
		
		if(amount>0)
		{
			System.out.println("Paying amount: " + amount + " using UPI");
		}
	}
	
}

class CardPayment extends Payment
{

	@Override
	void pay(double amount) 
	{
		validateAmount(amount);
		
		if(amount>0)
		{
			System.out.println("Paying amount: " + amount + " using Card");
		}
		
	}
	
}

class NetBankingPayment extends Payment
{

	@Override
	void pay(double amount) 
	{
		validateAmount(amount);
		
		if(amount>0)
		{
			System.out.println("Paying amount: " + amount + " using Net Banking");
		}
		
	}
	
}


public class PaymentService 
{

	public static void main(String[] args) 
	{
		Payment p;
		
		p = new UpiPayment();
		p.pay(-500);
		
		System.out.println("=============");
		
		p = new CardPayment();
		p.pay(3000);
	}

}
