package matin;

import java.util.Scanner;

public class p123 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			double S=0.0;
			long A[]= new long [20];

			for (int i=0; i<20; i++)
			{
				System.out.print("Enter N" + (i+1) + " = ");
				A[i]=user.nextLong();

				S=S+A[i];
			}
			for (int i=0; i<20; i++)
			{
				if (A[i]>(S/20.0))
					System.out.println(A[i]);
				
			}
		}


	}

}
