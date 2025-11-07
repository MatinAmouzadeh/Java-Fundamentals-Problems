package matin;

import java.util.Scanner;

public class p66 
{

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			
			double St=0;
			for (int x=0; x<100; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				long n=user.nextLong();
				
				long S1=0;
				int M=0;
				while (n>0)
				{
					S1=S1+(n%10);
					M++;
					n=n/10;
				}
				St=((S1*1.0)/M)+St; // میانگین اول
				
				
			}
			System.out.print((St*1.0)/100); // میانگین دوم
		}
	}

}
