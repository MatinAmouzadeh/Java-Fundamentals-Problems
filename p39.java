package matin;

import java.util.Scanner;

public class p39 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			long N=0;
			long max=0;
			for(int x=0; x<5; x++)
			{
				System.out.print("Enter N"+(x+1) + " = " );
				long n=user.nextLong();
				int c=0;
				for (int y=1; y<=n; y++)
				{
					if (n%y==0)
						c++;
				}
				if (c>max)
				{
					max=c;
					N=n;
				}
			}
			
			System.out.print(N);
		}
	}

}
