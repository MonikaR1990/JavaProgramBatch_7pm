package org.javatopics;

public class OperatorsExample1 
{

	public static void main(String[] args) 
	{
		//Arithmetic Operators
		
		// + , - , *, /, % 
		int a = 5;
		int b = 20;
		
		System.out.println(a+b);
		
		//Assignment Operator ( =, +=, -=, *=, /=)
		
		int c = 5;
		
		c += 5; // c = c + 5; c = 10;
		
		System.out.println(c);
		
		
		c -= 5; //c = c - 5;  c = 5
		
		System.out.println(c);
		
		c *= 2; //c = c * 2; c = 10
		
		System.out.println(c);
		
		c /= 2; //c = c / 2; c = 5;
		
		System.out.println(c);
		
		//Relational Operator (==, >=, <=, <, >)
		
		System.out.println(a==b);
		
		System.out.println(c==a);
		
		System.out.println(a>=b);
		
		System.out.println(a<=b);
		
		System.out.println(a<=c); //5<5
		
		//logical operator (&&, ||, !) (AND, OR, NOT)
		
		System.out.println(a>5 && b>5); // (5>5 && 20>5)
		
		System.out.println(a>5 || b>5);
		
		System.out.println(!true);
		
		System.out.println(a!=5);
		
		boolean isValid = false;
		
		System.out.println(!isValid);
		
		//Unary Operator
		
		int d = -8; //(unary negative)
		
		int e = +8; //(unary plus)
		
		int f = 5; //++ ==> f = 5 + 1
		
		System.out.println(f++); //6 //5 //first value print and then increment
		
		System.out.println(f); //6
		
		
		System.out.println(++f); //6 //7
		
		System.out.println(f); //7
		
		System.out.println(f--);  //7
		
		System.out.println(f); //6
		
		System.out.println(--f);
		
		System.out.println(f);
		
		
		//Bitwise Operator
		
		//&, |, `, ^, ~, <<, >>, //Backtick
		
		int g = 5;
		
		int h = 3;
		
		System.out.println(g&h);
		
		System.out.println(g|h);
		
		System.out.println(g^h);
		
		System.out.println(~g); //2's complements
		
		//Ternary Operator
		
		int age = 14;
		
		String result = (age >= 18) ? "Eligible" : "Not Eligble";
		
		System.out.println(result);
		
		
		
		boolean isEligible = (age >= 18) ? true : false;
		
		System.out.println(isEligible);
		
		
		char catagory = (age >= 18) ? 'A' : 'B';
		
		System.out.println(catagory);
		
		
		
		
		
	}

}
