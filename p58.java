package matin;

import java.util.Scanner;

public class p58 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N1= ");
			long n1=user.nextLong();
			
			System.out.print("Enter N2= ");
			long n2=user.nextLong();
			
			long min=n2;
			long max=n1;
			if (n1<=n2)
			{
				max=n2;
				min=n1;
			}
			
			for(int x=2;max%min!=0; x++)
			{
				max=max*x;
			}
			
			System.out.print(max);
		}
	}

}
