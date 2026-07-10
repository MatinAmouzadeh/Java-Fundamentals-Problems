package matin;

import java.util.Scanner;

public class p27 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N1= ");
			long min=user.nextLong();
			
			for (int x=2; x<=100; x++)
			{
				System.out.print("Enter N" + x + " = ");
				long n=user.nextLong();
				
				if(n<min)
					min=n;
			}
			
			System.out.print(min);
		}
	}

}
