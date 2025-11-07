package matin;

import java.util.Scanner;

public class p64 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			long S=0;//حاصل جمع کل
			for (int x=0; x<100; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				long n=user.nextLong();
				
				while (n>0)
				{
					S=S+(n%10);
					n=n/10;
				}
			}
			
			System.out.print(S);
		}
	}

}
