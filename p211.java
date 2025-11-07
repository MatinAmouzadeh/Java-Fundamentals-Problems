package matin;

import java.util.Scanner;

public class p211 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S1= ");
			String S1= user.nextLine();
			System.out.print("Enter String S2= ");
			String S2=user.nextLine();
			System.out.print("Enter String S3= ");
			String S3= user.nextLine();
			
			int c=0;
			int x;
			for (x=0; x<S1.length(); x++)
			{
				if (S1.charAt(x)==S2.charAt(c))
				{
					c++;
				}
				else
					c=0;
				if (c==S2.length())
					break;
			}
			
			String Return="";
			if (c==S2.length())
			{
				int y;
				for (y=0; y<=x-c; y++)
					Return+=S1.charAt(y);
				
				for (y=0; y<S3.length(); y++)
					Return+=S3.charAt(y);
				
				for (y=x+1; y<S1.length(); y++)
					Return+=S1.charAt(y);
				System.out.print(Return);
			}
			else
				System.out.print(S1);
			
			
			
			
		}
	}

}
