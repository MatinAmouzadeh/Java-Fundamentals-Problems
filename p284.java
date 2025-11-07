package matin;

import java.util.Scanner;

public class p284 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter Float= ");
			float x=user.nextFloat();
			
			float abs= abs(x);
			System.out.print(abs);
		}
	}
	
	public static float abs(float x)
	{
		if (x<0)
			return -x;
		else
			return x;
	}

}
