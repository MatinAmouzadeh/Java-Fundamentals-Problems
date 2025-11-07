package matin;

import java.util.Scanner;

public class p285 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			int C=divisor(n);
			
			System.out.print(C);
		}
	}

	public static int divisor (long n)
	{
		int C=0;
		for (int x=1; x<=n; x++)
		{
			if (n%x==0)
				C++;
		}
		return C;
	}
}
