package matin;

import java.util.Scanner;

public class p12 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long N=user.nextLong();
			
			for (int x=1; x<=N; x++)
			{
				if (N%x==0)
					System.out.println(x);
			}
		}
	}

}
