package matin;

import java.util.Scanner;

public class p21 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			long S=0;
			int C=0;
			
			for (int x=1;x<=n; x++)
			{
				if (n%x==0)
				{
					C++;
					S=S+x;
				}
				
			}
			
			System.out.print((S*1.0)/C);
		}
	}

}
