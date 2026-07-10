package matin;

import java.util.Scanner;

public class p131 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			long A[]=new long [20];
			
			for (int i=0; i<20; i++)
			{
				System.out.print("Enter N"+ (i+1) + " = ");
				A[i]=user.nextLong();
			}
			
			for (int i=4; i<19; i++)
			{
				A[i]=A[i+1];
			}
			
			for(int i=0; i<19; i++)
				System.out.println(A[i]);
			
		}
	}

}
