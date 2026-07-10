package matin;

import java.util.Scanner;

public class p148 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();

			long A[]= new long [n];
			int cA=n;

			for (int x=0; x<n; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				A[x]=user.nextLong();
			}
			int Max=0;
			long Save=-0;
			int C=0;
			for (int x=0; x<n; x++)
			{
				C=0;
				for (int y=x; y<n; y++)
				{
					if (A[y]==A[x])
						C++;
				}

				if (Max<C)
				{
					Max=C;
					Save=A[x];
				}
				for (int y=0; y<cA; y++)//shift
				{
					if (A[y]==A[x])//Shift
						for (int z=y; z<cA-1; z++)
						{
							A[z]=A[z+1];
						}
				}
			}
			boolean flag=true;
			if (Save==-0)
			{
				flag=false;
				System.out.print("Error");
			}
			if (flag==true)
				System.out.print(Save);


		}
	}

}
