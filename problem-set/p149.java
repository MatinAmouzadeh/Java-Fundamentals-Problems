package matin;

import java.util.Scanner;

public class p149 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n= user.nextInt();
			
			long A[]= new long [n];
			int cA=n;
			
			for (int x=0; x<n; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				A[x]=user.nextLong();
			}
			
			long Max=0;
			int Save=-1;
			
			for (int x=0; x<cA; x++)
			{
				int C=0;
				for (int y=x; y<cA; y++)
				{
					if (A[y]==A[x])
						C++;
				}
				
				if (C>Max)
				{
					Max=C;
					Save=x;
				}
				
				for (int y=x; y<cA; y++)
				{
					if (A[y]==A[x])
						for (int z=y; z<cA-1; z++)
							A[z]=A[z+1];
				}
			}//End for
		
			boolean flag=true;
			if (Save==-1)
			{
				flag=false;
				System.out.print("ERROR");
			}
			
			if (flag==true)
				System.out.print(Save);
		}
	}

}
