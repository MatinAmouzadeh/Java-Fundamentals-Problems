package matin;

import java.util.Scanner;

public class p281 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N1= ");
			int x=user.nextInt();
			
			System.out.print("Enter N2= ");
			int y=user.nextInt();
			
			int min=Min(x, y);
			System.out.print(min);
		}
	}
	
	public static int Min (int x , int y)
	{
		if (x>y)
			return y;
		else
			return x;
	}

}
