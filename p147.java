package matin;

import java.util.Scanner;

public class p147 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();
			
			long A[]=new long [n];
			
			long B[]= new long [n];
			int cB=0;
			
			for (int x=0; x<n; x++)
			{
				System.out.print("Enter N" + (x+1)+ " = ");
				A[x]= user.nextLong();
			}
			
			for (int x=0; x<n; x++)
			{
				int c=0;
				for(int y=0; y<n; y++)
				{
					if (A[y]==A[x])
						c++;
				}
				B[cB]=c;
				cB++;
			}
			
			for (int x=0; x<cB; x++)
			{
				System.out.println(B[x]);
			}
			
			
			
		}
	}

}
