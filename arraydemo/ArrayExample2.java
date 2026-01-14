package org.arraydemo;

public class ArrayExample2 
{

	public static void main(String[] args) 
	{
		
		int[] arr = {10,20,30,40,50};
		
		int sum = 0;
		
		for(int i = 0; i<arr.length;i++)
		{
			sum = sum + arr[i];
			
			//sum = 0 + 10 = 10
			
			//sum = 10 + arr[1] = 10 + 20 = 30
			
			//sum = 30 + arr[2] = 30 + 30 = 60
			
			//sum = 60 + arr[3] = 60 + 40 = 100
			
			//sum = 100 + arr[5] = 100 + 50 = 150
			
		}
		
		System.out.println(sum);
	}

}
