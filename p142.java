package matin;

import java.util.Scanner;

public class p142 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();
			
			long A[]=new long [n];
			
			for (int i=0; i<n; i++)
			{
				System.out.print("Enter N" + (i+1) + " = ");
				A[i]=user.nextLong();
			}
			
			System.out.print("Enter K= ");
			int K=user.nextInt();
			
			System.out.print("Enter M= ");
			long M=user.nextLong();
			
			A[K-1]=M;
			
			for (int i=0; i<n; i++)
			{
				System.out.println("A[" + i + "]= " + A[i]);
			}
		}
	}

}
