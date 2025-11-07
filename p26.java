package matin;

import java.util.Scanner;

public class p26 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			long S=0;
			for (int x=1; x<=10; x++)
			{
				System.out.print("Enter N" + x +"= ");
				long n=user.nextLong();
				S=S+n;
			}
			System.out.print((S*1.0)/10);
		}
	}

}
