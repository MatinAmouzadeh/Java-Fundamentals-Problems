package matin;

import java.util.Scanner;

public class p140 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N=");
			int n=user.nextInt();
			long A[]=new long [n];
			
			int x;
			int i;
			
			for (x=0; x<n; x++)//آرایه گرفتن
			{
				System.out.print("Enter N" + (x+1) + " = ");
				A[x]=user.nextLong();
			}
			for (x=0; x<n; x++)
			{
				if (A[x]%2==0)
				{
					for (i=x; i<n-1;i++)
					{
						A[i]=A[i+1];
					}
					n=n-1;
				}
			}
			
			for (x=0; x<n; x++)
			{
				System.out.println(A[x]);
			}
		}

	}

}
