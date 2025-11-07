package matin;

import java.util.Scanner;

public class p127 {

	public static void main(String[] args) 
	{
		Scanner user =new Scanner(System.in);
		{	
			System.out.print("Enter N= ");
			
			int n= user.nextInt();
		
			long A[]=new long [n];
			
			for (int i=0; i<n; i++)
			{
				System.out.print("Enter N"+ (i+1) + " = ");
				A[i]= user.nextLong();
			}
			
			for (int i=n-1; i>=0; i--)
			{
				System.out.println(A[i]);
			}
			
		}
	}

}
