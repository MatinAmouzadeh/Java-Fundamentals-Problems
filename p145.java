package matin;

import java.util.Scanner;

public class p145 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();
			
			long A[]= new long [n];
			
			for (int x=0; x<n; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				A[x]=user.nextLong();
			}
			
			System.out.print("Enter M= ");
			int m=user.nextInt();
			
			long B[]= new long [n];
			int cB=0;
			
			long M;
			for (int x=0; x<m; x++)
			{
				System.out.print("Enter M" + (x+1)+ " = ");
				M=user.nextLong();
				for (int y=0; y<n; y++)
				{
					if (A[y]==M)
					{
						B[cB]=M;
						cB++;
					}
				}
			}
			
			for (int y=0; y<cB; y++)
			{
				System.out.println(B[y]);
			}			
			
		}
	}

}
