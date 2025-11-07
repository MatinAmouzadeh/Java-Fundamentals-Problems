package matin;

import java.util.Scanner;

public class p19 {

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			long S=0;
			for (int x=2; x<=n; x=x+2)
				if (n%x==0)
					S=S+x;
			
			System.out.print(S);
		}
	}

}
