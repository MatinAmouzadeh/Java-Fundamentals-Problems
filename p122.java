package matin;

import java.util.Scanner;

public class p122 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			long A[]= new long [20];
			
			for (int x=0; x<20; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				
				A[x]= user.nextLong();
			}
			
			for (int x=19; x>=0; x--)
			{
				System.out.println("A[" + x + "]=" + A[x]);
			}
		}
	}

}
