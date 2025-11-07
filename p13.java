package matin;

import java.util.Scanner;

public class p13 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			for (int x=1; x<=n; x=x+2)
			{
				if (n%x==0)
					System.out.println(x);
			}
		}
		
	}

}
