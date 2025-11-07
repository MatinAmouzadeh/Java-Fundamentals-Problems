package matin;

import java.util.Scanner;

public class p210 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S1= ");
			String S1= user.nextLine();
			
			System.out.print("Enter String S2= ");
			String S2= user.nextLine();
			
			
			String Return="";
			int c=0;
			int x;
			for (x=0; x<S1.length(); x++) //چک میکنیم ببینیم اصلا اس 2 در اس 1 هست یا نه
			{
				if (S1.charAt(x)==S2.charAt(c))
				{
					c++;
				}
				else
				{
					c=0;
				}
				if (c==S2.length())
					break;
			}
			
			if (c==S2.length())
			{
				for(int y=0; y<=x-c; y++)
					Return+=S1.charAt(y);
				for (int y=x+1; y<S1.length(); y++)
					Return+=S1.charAt(y);
			
				System.out.print(Return);
			}	
			
			else
				System.out.print(S1);
		}
	}

}
