package matin;

import java.util.Scanner;

public class p25 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			long p=1;
			for (int x=1; x<=n; x++)
			{
				p=p*x;
			}
			System.out.print(p);
		}
	}

}
