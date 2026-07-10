package matin;

import java.util.Scanner;

public class p1 
{
	public static void main(String[] args)
	{
		Scanner user = new Scanner (System.in);
		{
			System.out.print("Enter N: ");
			int n=user.nextInt();
			while(n<1 || n>365)
			{
				System.out.print("Enter N: ");
				n=user.nextInt();
			}
			int M;
			if (n<187)
				if (n%31==0)
					M=n/31;
				else
					M=(n/31)+1;

			else if (n>=187 && n<337)
				if ((n-186)%30==0)
					M=((n-186)/30)+6;
				else
					M=((n-186)/30)+7;
			else 
				M=12;

			System.out.print("ماه جاری= " + M);



		}
	}
}
