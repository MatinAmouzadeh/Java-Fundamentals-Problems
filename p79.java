package matin;

import java.util.Scanner;

public class p79 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			int M=0;
			for (int x=1; x<=5; x++)
			{
				System.out.print("Enter N" + x+ " = ");
				long n= user.nextLong();
				boolean flag=true;
				for (int y=1; y*y<=n && flag==true ; y++)
				{
					if (y*y==n)
					{
						M++;
						flag=false;
					}
						
					
				}
				
			}

			System.out.print(M);
		}
	}

}
