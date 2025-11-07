package matin;

import java.util.Scanner;

public class p150 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n= user.nextInt();
			
			long A[]= new long [n];
			int cA=0;
			
			
			boolean flag=true;
			for (int x=0; x<n; x++)
			{
				flag=true;
				System.out.print("Enter N" + (x+1) + " = ");
				long M= user.nextLong();
				for(int y=0; y<cA; y++)
				{
					if (A[y]==M)
					{
						flag=false;
						break;
					}
				}
				
				if (flag==true)
				{
					A[cA]=M;
					cA++;
				}
			}
			
			for (int x=0; x<cA; x++)
			{
				System.out.println(A[x]);
			}
		}
	}

}
