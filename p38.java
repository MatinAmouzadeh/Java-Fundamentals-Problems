package matin;

import java.util.Scanner;

public class p38 {

	public static void main(String[] args)
	{
		Scanner user= new Scanner(System.in);
		{
			int c=0;
			for (int x=0; x<100; x++)
			{
				System.out.print("Enter N"+(x+1) + " = " );
				long n=user.nextLong();
				
				if (n%2!=0)
					c++;
			}
			
			System.out.print(c);
		}
	}

}
