package matin;

import java.util.Scanner;

public class p283 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int x=user.nextInt();
			
			int abs=abs(x);
			System.out.print(abs);
		}
	}
	
	public static int abs(int x)
	{
		if (x<0)
			return -x;
		else
			return x;
	}

}
