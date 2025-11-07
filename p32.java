package matin;

import java.util.Scanner;

public class p32 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			for (int x=10; x<=n; x++)
			{
				if (n%x==0)
					if (x<100)
						System.out.println(x);
			}
		}
	}

}
