package matin;

import java.util.Scanner;

public class p161 
{

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n= user.nextInt();
			
			long A[]= new long [n];
			
			for (int x=0; x<n; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				A[x]= user.nextLong();
			}
			
			long temp;
			for (int x=0; x<n; x++)
			{
				for (int y=0; y<n-x-1; y++)
				{
					if (A[y]>A[y+1])
					{
						temp=A[y];
						A[y]=A[y+1];
						A[y+1]=temp;
					}
				}
			}
			
			if (n%2==0)
				System.out.print(((A[n/2]+A[(n/2)-1])*1.0)/2);
			else
				System.out.print(A[n/2]);
		}
	}

}
