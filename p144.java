package matin;

import java.util.Scanner;

public class p144 
{
	public static void main(String[] args)
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();
			long A[]=new long [2*n];
			
			int y=1;
			for (int x=0; x<(2*n); x=x+2)
			{
				long N=0;
				System.out.print("Enter N"+ (y++) + " = ");
				N=user.nextLong();
				A[x]=N;
				int C=0;
				
				if (N<0)
					N=-N;
				
				while(N>0)
				{
					N=N/10;
					C++;
				}
				A[x+1]=C;
			}
			
			for (int x=0; x<(2*n); x=x+2)
			{
				System.out.println(A[x] + "=" + A[x+1]);
			}
		}
	}
}
