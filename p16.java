package matin;

import java.util.Scanner;

public class p16 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			int c=0;
			for (int x=1; x<=n; x++)
				if (n%x==0)
					c++;
			
			System.out.print(c);
		}
	}

}
