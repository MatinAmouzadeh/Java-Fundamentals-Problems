package matin;

import java.util.Scanner;

public class p28 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			long max=0;
			for (int x=1; x<=5; x++)
			{
				System.out.print("Enter N" + x + " = ");
				long n=user.nextLong();
				
				if(n>max)
					max=n;
			}
			
			System.out.print(max);
		}
		
	}

}
