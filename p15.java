package matin;

import java.util.Scanner;

public class p15 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			int S=0;
			for (int x=1; x<=n; x++)
				if (n%x==0)
					S=S+x;
			System.out.print(S);
			
		}
	}
	

}
