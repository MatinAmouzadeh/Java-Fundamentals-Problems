package matin;

import java.util.Scanner;

public class p77 {

	public static void main(String[] args) 
	{
		Scanner user =new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();

			for (long x=1; x<=n; x++)
			{
				if (x*x==n)
				{
					System.out.print("yes bro" + "\n" + x + "^2");
					break;
				}
				
				if (x*x>n)
				{
					System.out.print("No bro");
					break;
				}
			}
		}
	}

}
