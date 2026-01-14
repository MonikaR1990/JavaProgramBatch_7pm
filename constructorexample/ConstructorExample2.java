package org.constructorexample;

class BankAccount
{
	int accountNumber; //65346354   //Instance Variable
	String holderName; //Latha
	double balance; //45000.00
	
	public BankAccount(int accountNumber, String holderName, double balance) //local variabale
	{
		this.accountNumber = accountNumber;
		this.holderName = holderName; //Latha
		this.balance = balance; //45000.00
	}
	
	void display()
	{
		System.out.println("Account Balance: " + accountNumber);
		System.out.println("Holder Name: " + holderName);
		System.out.println("Remaining Balance: " + balance);
	}
	
}

public class ConstructorExample2 
{
	public static void main(String[] args) 
	{
		BankAccount ba = new BankAccount(65346354, "Latha", 45000.00);
		ba.display();
	}
}
