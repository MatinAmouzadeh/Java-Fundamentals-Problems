package matin;

import java.util.Scanner;

public class p209 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String1= ");
			String S= user.nextLine();
			
			System.out.print("Enter Char= ");
			char C= user.next().charAt(0);
			
			String Return="";
			for (int x=0; x<S.length(); x++)
			{
				if (S.charAt(x)!=C)
					Return+=S.charAt(x);
			}
			
			System.out.print(Return);
		}
	}

}
