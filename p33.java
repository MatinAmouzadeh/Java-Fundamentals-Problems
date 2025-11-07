package matin;

import java.util.Scanner;

public class p33 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			long S=0;
			for (int x=10; x<=n; x++)
			{
				if (n%x==0)
					if (x<100)
						S=S+x;
			}
			
			System.out.print(S);
		}
	}

}
