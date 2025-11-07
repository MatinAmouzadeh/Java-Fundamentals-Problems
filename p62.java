package matin;

import java.util.Scanner;

public class p62 
{

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			boolean flag=true;
			
			long c=1;
			long a = 0;
			long b=1;
			while(true)
			{
				if (n==0||n==1)
				{
					System.out.println("yes bro");
					break;
				}
				
				a=b;
				b=c;
				c=a+b;
				
				if (c==n)
				{
					System.out.println("yes bro");
					break;
				}
				if (c>n)
				{
					System.out.print("no bro");
					break;
				}
			}
		}
	}

}
