package matin;

import java.util.Scanner;

public class p37 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			int S=0;
			for (int x=0; x<100; x++)
			{
				System.out.print("Enter N"+ (x+1) + " = ");
				long n=user.nextLong();
				
				int c=0;
				for (int y=1; y<=n; y++)
				{
					if (n%y==0)
						c++;
				}
				if (c==2)
					S=S+x;
			}
			System.out.print(S);
			
		}
	}

}
