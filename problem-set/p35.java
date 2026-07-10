package matin;

import java.util.Scanner;

public class p35 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			long S=0;
			int c=0;
			for (int x=10; x<=n && x<100; x++)
			{
				if (n%x==0)
				{
					S=S+x;
					c++;
				}
			}
			
			System.out.print((S*1.0)/c);
		}
	}

}
