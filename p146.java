package matin;

import java.util.Scanner;

public class p146 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N=");
			int n=user.nextInt();
			
			long A[]= new long [n];
			
			for (int x=0; x<n; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				A[x]=user.nextLong();
			}
			
			int C=0;
			System.out.print("Enter M=");
			long m=user.nextLong();
			for (int x=0; x<n; x++)
			{
				if(A[x]==m)
					C++;
			}
			System.out.print(C);
			
		}
	}

}
