package matin;

import java.util.Scanner;

public class p212 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S= ");
			String S=user.nextLine();
			
			System.out.print("Enter Char C= ");
			char C= user.next().charAt(0);
			
			
			String Return="";
			for (int x=0; x<S.length(); x++)
			{
				if (S.charAt(x)!=C)
					Return+=S.charAt(x);
				else
				{
					Return+=" ";
					Return+=S.charAt(x);
				}
			}
			
			for (int x=0; x<Return.length(); x++)
			{
				if (Return.charAt(x)!=' ')
					System.out.print(Return.charAt(x));
				else
					System.out.println();
			}
		}
	}

}
