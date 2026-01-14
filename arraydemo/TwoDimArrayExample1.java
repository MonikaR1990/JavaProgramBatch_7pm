package org.arraydemo;

public class TwoDimArrayExample1 
{

	public static void main(String[] args) 
	{
		
		int[][] marks = {
						{80,90,100}, {50,60,40},{10,20,30}
						};
		
		for(int i = 0; i<3; i++) //Row //Outer loop
		{
			for(int j = 0; j<3; j++) //columns //inner loop
			{
				System.out.print(marks[i][j] + " ");
			}
			System.out.println();
		}
		
	}

}
