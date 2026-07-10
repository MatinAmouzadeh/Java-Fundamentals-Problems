package matin;

import java.util.Scanner;

public class p124 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			long A[]= new long [20];
			
			double S=0.0;
			
			for (int i=0; i<20; i++)
			{
				System.out.print("Enter N" + (i+1)+ " = ");
				
				A[i]=user.nextLong();
				S=S+A[i];
			}
			int N=0;
			for (int i=0; i<20; i++)
			{
				if (A[i]>(S/20.0))
					N++;
			}
			
			System.out.print(N);
		}
	}

}
