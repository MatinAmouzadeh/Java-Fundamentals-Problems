package matin;

import java.util.Scanner;

public class p36 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			int m=0;
			for (int x=0; x<100; x++)
			{
				int c=0;
				System.out.print("Enter N"+ (x+1)+ " = ");
				long n=user.nextLong();
				for (int y=1; y<=n; y++)
				{
					if (n%y==0)
						c++;
				}
				if (c==2)
					m++;
			}
			
			System.out.print(m);
		}
	}

}
