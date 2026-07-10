package matin;

import java.util.Scanner;

public class p18 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n= user.nextLong();
			
			int c=0;
			for (int x=1; x<=n; x=x+2)
				if (n%x==0)
					c++;
			
			System.out.print(c);
		}
		
	}

}
