package matin;

import java.util.Scanner;

public class p154 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.println("a...b");
			
			System.out.print("a= ");
			long a=user.nextLong();
			
			System.out.print("b= ");
			long b=user.nextLong();
			
			long M=(long) (a+Math.random()*b);
			
			System.out.print("Rendom= " + M);
		}
	}

}
