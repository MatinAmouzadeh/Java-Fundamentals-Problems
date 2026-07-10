package matin;

import java.util.Scanner;

public class p24 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			int C=0;
			for (int x=1; x<=n; x++)
			{
				if (n%x==0)
				{
					C++;
				}
			}
			if (C==2)
				System.out.print("yes bro");
			else
				System.out.print("no bro");
		}
	}

}
