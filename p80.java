package matin;

import java.util.Scanner;

public class p80 
{
	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			int K=0;
			
			for (int x=1; x<=5; x++)
			{
				System.out.print("Enter N" + x + " = ");
				long n=user.nextLong();
				
				for (int y=1; y<=n; y++)
				{
					if(y*y==n)
						if(n%2==0)
							K++;
				}

			}
			
			System.out.print(K);
		}

	}
}
