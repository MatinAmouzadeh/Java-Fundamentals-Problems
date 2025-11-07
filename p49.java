package matin;

import java.util.Scanner;

public class p49 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			long p=1;
			while (n>0)
			{
				if ((((n%10)*1.0)%2==0))
					p=p*(n%10);
				
				n=n/10;
			}
			
			System.out.print(p);
		}
	}

}
