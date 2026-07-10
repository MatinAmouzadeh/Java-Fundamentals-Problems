package matin;

import java.util.Scanner;

public class p65 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			int c=0;
			for (int x=0; x<100; x++)
			{
				System.out.print("Emter N" + (x+1) + " = ");
				long n=user.nextLong();
				
				while(n>0)
				{
					n=n/10;
					c++;
				}
			}
			
			System.out.print(c);
			
		}
	}

}
