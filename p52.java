package matin;

import java.util.Scanner;

public class p52 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			int c=0;
			long S=0;
			while (n>0)
			{
				if (((n%10)*1.0)%2==0)
				{
					c++;
					S=S+(n%10);
				}
				n=n/10;
			}
			
			System.out.print((S*1.0)/c);
		}
	}

}
