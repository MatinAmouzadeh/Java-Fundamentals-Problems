package matin;

import java.util.Scanner;

public class p22 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			long S=0;
			int C=0;
			for (int x=2; x<=n; x=x+2)
			{
				if (n%x==0)
				{
					S=S+x;
					C++;
				}
			}
			
			System.out.print((S*1.0)/C);
			
		}
	}

}
