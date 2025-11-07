package matin;

import java.util.Scanner;

public class p47 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			int c=0;
			while (n>0)
			{
				if (((n%10)*1.0)%2!=0)
					c++;
				
				n=n/10;
			}
			
			System.out.print(c);
		}
	}

}
