package matin;

import java.util.Scanner;

public class p160 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();
			
			System.out.print("Enter N1= ");
			long M1=user.nextLong();
			long M2;
			
			for (int x=0; x<n-1; x++)
			{
				System.out.print("Enter N" + (x+2) + " = ");
				M2=user.nextLong();
				if (M2<M1)
				{
					System.out.print("ERROR \n" + M2 + " < " + M1);
					break;
				}
				
				M1=M2;
			}
		}
	}

}
