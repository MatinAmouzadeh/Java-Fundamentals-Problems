package matin;

import java.util.Scanner;

public class p23 {

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			System.out.print("Enter N1= ");
			long n1=user.nextLong();
			
			System.out.print("Enter N2= ");
			long n2=user.nextLong();
			
			long max=0;
			long min=0;
			
			if (n1<=n2)
			{
				max=n2;
				min=n1;
			}
			else 
			{
				max=n1;
				min=n2;
			}
			
			long kmm=max;
			
			for (int x=2;kmm%min!=0 ; x++)
			{
				kmm=max*x;
			}
			System.out.println("ک م م" +" = "+ kmm);
			
			System.out.print("ب م م" +" = "+ (n1*n2*1.0)/kmm );
			
			
				
		}
	}

}
