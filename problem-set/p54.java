package matin;

import java.util.Scanner;

public class p54 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			while(n>0)
			{
				System.out.print(n%10);
				n=n/10;
			}
		}
	}

}
