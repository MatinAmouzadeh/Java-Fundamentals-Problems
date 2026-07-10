package matin;

import java.util.Scanner;

public class p121 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			long A[]=new long [5];
			
			for (int i=0; i<5; i++)
			{
				System.out.print("Enter N"+ (i+1) + "= ");
				
				A[i]=user.nextLong();
			}
			
			for (int i=4; i>=0; i--)
			{
				System.out.println("A[" + i + "]= " + A[i]);
			}
		}
	}

}
