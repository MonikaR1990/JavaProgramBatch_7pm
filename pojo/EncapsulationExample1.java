package org.pojo;

class BankAccount
{
	private String accountHolderName; //Bala
	private double balance; //110
	
	public void setAccounHolderName(String name)
	{
		accountHolderName	= name; //bala
	}
	public String getAccountHolderName()
	{
		return accountHolderName;  //Bala
	}
	 public void setBalance(double amount)
	 {
		 if(amount>=0)
		 {
			 balance = amount; //110
		 }
		 else
		 {
			 System.out.println("Invalid Amount");
		 } 
	 }
	 
	 public double getBalance()
	 {
		return balance; //110
	 }
	
}

public class EncapsulationExample1 
{

	public static void main(String[] args) 
	{
		BankAccount ba = new BankAccount();
		ba.setAccounHolderName("Bala");
		ba.setBalance(110);
		
		System.out.println(ba.getAccountHolderName());//Bala
		
		
		String accountHolderName = ba.getAccountHolderName();
		
		System.out.println(accountHolderName);
		
		double balance = ba.getBalance(); //110
		
		System.out.println(balance);
	}

}
