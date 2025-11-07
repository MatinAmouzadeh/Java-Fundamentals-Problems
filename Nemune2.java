package matin;

import java.util.Scanner;

public class Nemune2 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			long N=n;
			
			long S=0;
			int c=0;
			
			while (n>0)
			{
				S+=(n%10);
				c++;
				
				n=n/10;
			}
			
			double L=(S*1.0)/c;
			
			while (N>0)
			{
				if (N%10<L)
					System.out.println(N%10);
				N=N/10;
			}
		}
	}

}
