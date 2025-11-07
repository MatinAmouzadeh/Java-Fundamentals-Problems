package matin;

import java.util.Scanner;

public class p45 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			int c=0;
			while(n>0)
			{
				n=n/10;
				c++;
			}
			
			System.out.print(c);
		}
	}

}
