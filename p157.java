package matin;

import java.util.Scanner;

public class p157 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n= user.nextInt();

			int A[]= new int [n];

			int B[]= new int [n];
			int cB=0;

			System.out.println("1<N<10");
			for (int x=0; x<n; x++)
			{
				System.out.print("Enter N"+ (x+1) + " = ");
				long N=user.nextLong();
				if(N<10 && N>1)
					A[x]=(int) N;
				else
				{
					System.out.println("ERROR \n1<N<10");
					x--;
				}
			}

			int C=0;
			for (int x=0; x<n; x++)
			{
				C=0;
				for (int y=0; y<n; y++)
				{
					if (A[y]==A[x])
						C++;
				}

				B[x]=C;
			}

			for (int x=0; x<n; x++)
			{
				System.out.println(A[x] + " = " + B[x]);
			}
		}
	}

}
