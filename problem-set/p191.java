package matin;

import java.util.Scanner;

public class p191 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S= ");
			String S=user.nextLine();
			
			System.out.print("Enter Char C= ");
			String K=user.next();
			
			for (int x=0; x<S.length(); x++)
			{
				if (S.charAt(x)==K.charAt(0))
					System.out.println(x+1);
			}
		}
	}

}
