package matin;

import java.util.Scanner;

public class p11 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long N=user.nextLong();
			
			for (int x=1; x<=N; x++)
				System.out.println(x);
		}
	}

}
