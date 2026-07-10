package matin;

import java.util.Scanner;

public class p129 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n= user.nextInt();
			
			long A[]= new long [n];
			
			for (int i=0; i<n; i++)
			{
				System.out.print("Enter N"+ (i+1) + " = ");
				A[i]= user.nextLong();
			}
			
			System.out.print("Enter M= ");
			int M= user.nextInt();
			
			for (int i=0; i<n; i++)
			{
				if (A[i]==M)
					System.out.println("i= " + (i+1));
			}
					
		}
	}

}
