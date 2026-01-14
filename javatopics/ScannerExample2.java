package org.javatopics;

import java.util.Scanner;

public class ScannerExample2 {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number 1:");
		
		int num1 = sc.nextInt();
		
		System.out.print("Enter number 2:");
		
		int num2 = sc.nextInt();
		
		
		System.out.print("Enter operator (+, -, *, /): ");
		char op = sc.next().charAt(0);
		
		switch(op)
		{
		case '+':
			System.out.println(num1+num2);
			break;
		case '-':
			System.out.println(num1+num2);
			break;
		case '*':
			System.out.println(num1*num2);
			break;
		case '/':
			System.out.println(num1/num2);
			break;
		default:
			System.out.println("Wrong Operator");
		}

	}

}
