package matin;

import java.util.Scanner;

public class p34 {

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			int c=0;
			for (int x=10; x<=n && x<100; x++)
				if (n%x==0)
					c++;
			
			System.out.print(c);
		}
	}

}
