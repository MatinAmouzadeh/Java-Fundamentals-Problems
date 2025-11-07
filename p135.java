package matin;

import java.util.Scanner;

public class p135 
{

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int N=user.nextInt();
			
			long A[]= new long [N];
			
			int i;
			for (i=0; i<N; i++)
			{
				System.out.print("Enter N" + (i+1) + " = " );
				
				A[i]=user.nextLong();
			}
			
			System.out.print("Enter M= ");
			int M=user.nextInt();
			
			
			long temp;
			for (i=0; i<M; i++)
			{
				temp=A[N-1];
				for (int x=0; x<N-1; x++)
				{
					A[N-1-x]=A[N-2-x];
				}
				A[0]=temp;
				
			}
			
			for (int x=0; x<N; x++)
			{
				System.out.print(A[x] + "  ");
			}
		}
	}

}
