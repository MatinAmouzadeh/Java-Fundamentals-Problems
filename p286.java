package matin;

import java.util.Scanner;

public class p286 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();
			long A[]= new long [n];
			
			System.out.println("از کوچیک به بزرگ");
			System.out.print("Enter A[0]= ");
			A[0]=user.nextLong();
			for (int x=1; x<n; x++)
			{
				System.out.print("Enter A[" + x + "]= ");
				A[x]=user.nextLong();
				if (A[x]<A[x-1])
					System.out.print("ERROR");
			}
			
			System.out.print("Enter M= ");
			int m=user.nextInt();
			long B[]= new long [m];
			System.out.print("Enter B[0]= ");
			B[0]=user.nextLong();
			
			for (int x=1; x<m; x++)
			{
				System.out.print("Enter B[" + x + "]= ");
				B[x]=user.nextLong();
				if (B[x]<B[x-1])
					System.out.print("ERROR");
			}
			
			long C[]= new long [m+n];
			int cC=Merging(A, n, B, m, C);
			
			for (int x=0; x<cC; x++)
			{
				System.out.println("C["+x+"]= " + C[x]);
			}
			
		}
		
	}
	
	public static int Merging(long A[], int n, long B[] , int m, long C[])
	{
		int cC=0;
		int x=0;
		int y=0;
		
		while(x<n && y<m)
		{
			if (A[x]<B[y])
			{
				C[cC++]=A[x];
				x++;
			}
			else if (A[x]>B[y])
			{
				C[cC++]=B[y];
				y++;
			}
			else
			{
				C[cC++]=A[x];
				x++;
				y++;
			}
		}
		if (x==n)
			for (int p=y; p<m; p++)
				C[cC++]=B[p];
		
		else if (y==m)
			for (int p=x; p<n; p++)
				C[cC++]=A[p];
		
		return cC;
	}

}
