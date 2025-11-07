package matin;

import java.util.Scanner;

public class p2 
{

	public static void main(String[] args) 
	{
		Scanner user = new Scanner (System.in);
		{
			System.out.print("Enter N: ");
			int n=user.nextInt();
			while(n<1 && n>365)
			{
				System.out.print("Enter N: ");
				n=user.nextInt();
			}
			
			int R=0;
			int L;
			if (n<187)
			{
				L=n/31;
				R=n-(L*31);
			}
				
			else if (n>=187 && n<337)
			{
				n=n-186;
				L=(n/30);
				R=(n-(L*30))%30;
			}
			else
				System.out.print(n-336);
			
			System.out.print(R);
		}
	}

}
