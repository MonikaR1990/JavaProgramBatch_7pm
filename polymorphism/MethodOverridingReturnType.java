package org.polymorphism;

class Billing //Parent Class
{
	double calculateBill(double counsultationFees)
	{
		return counsultationFees;
	}
}
class OPBilling extends Billing
{
	double calculateBill(double counsultationFees)
	{
		System.out.println("OP Billing: Only Consultation fee applied");
		return counsultationFees; //300
	}
}
class IPBilling extends Billing
{
	double calculateBill(double counsultationFees)
	{
		double roomCharge = 1500;
		double medicineCharge = 800;
		double total = counsultationFees + roomCharge + medicineCharge;
		
		System.out.println("IP Billing: Consultation + Room + Medicine");
		return total;	
	}
}

class surgeryBilling extends Billing
{
	double calculateBill(double counsultationFees)
	{
		double surgeryFees = 50000;
		double icuCharge = 5000;
		double medicineCharge = 800;
		
		System.out.println("Surgery Billing: Consultation + Surgery Fees + ICU Charge + Medicine");
		double total = counsultationFees + surgeryFees + icuCharge + medicineCharge;
		return total;
	}
	
}
public class MethodOverridingReturnType 
{

	public static void main(String[] args) 
	{
		Billing b = new Billing();
	
		
		b = new surgeryBilling();
		double totalSpent = b.calculateBill(300); //56100
		System.out.println(totalSpent); 
		
		double overallFees = totalSpent + 5000;
		
		System.out.println(overallFees);
		
		
		
		
		
		
		
	}

}
