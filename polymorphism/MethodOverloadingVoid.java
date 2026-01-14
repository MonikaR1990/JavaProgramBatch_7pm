package org.polymorphism;

class Billing1 //Parent Class
{
	void calculateBill(double counsultationFees)
	{
		System.out.println(counsultationFees);
	}
}
class OPBilling1 extends Billing1
{
	void calculateBill(double counsultationFees)
	{
		System.out.println("OP Billing: Only Consultation fee applied");
		System.out.println(counsultationFees); //300
	}
}
class IPBilling1 extends Billing1
{
	void calculateBill(double counsultationFees)
	{
		double roomCharge = 1500;
		double medicineCharge = 800;
		double total = counsultationFees + roomCharge + medicineCharge;
		
		System.out.println("IP Billing: Consultation + Room + Medicine");
		System.out.println(total);	
	}
}

class surgeryBilling1 extends Billing1
{
	void calculateBill(double counsultationFees)
	{
		double surgeryFees = 50000;
		double icuCharge = 5000;
		double medicineCharge = 800;
		
		System.out.println("Surgery Billing: Consultation + Surgery Fees + ICU Charge + Medicine");
		double total = counsultationFees + surgeryFees + icuCharge + medicineCharge;
		System.out.println(total);
	}
	
}

public class MethodOverloadingVoid {

	public static void main(String[] args) 
	{
		Billing1 b = new Billing1();
		
		b = new OPBilling1();
		b.calculateBill(300);
		
		b = new IPBilling1();
		b.calculateBill(300);
		
		b = new surgeryBilling1();
		b.calculateBill(300);
		
		b.calculateBill(300);
	}

}
