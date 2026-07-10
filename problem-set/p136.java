package matin;

import java.util.Scanner;

public class p136 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int N= user.nextInt();
			
			long A[]=new long [N];
			
			int i;
			for (i=0; i<N; i++)
			{
				System.out.print("Enter N" + (i+1) + " = ");
				A[i]=user.nextLong();
			}
			
			long temp;
			for (i=0; i<N/2; i++)
			{
				temp= A[i];
				A[i]=A[9-i];
				A[9-i]=temp;
			}
			
			for (i=0; i<N; i++)
			{
				System.out.print(A[i] + "  ");
			}
		}
	}

}
