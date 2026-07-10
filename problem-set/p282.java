package matin;

import java.util.Scanner;

public class p282 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter Float1= ");
			float x=user.nextFloat();
			
			System.out.print("Enter Float2= ");
			float y=user.nextFloat();
			
			float Min=Min(x, y);
			
			System.out.print(Min);
		}
	}
	
	public static float Min(float x, float y)
	{
		if (y<x)
			return y;
		else
			return x;
	}

}
