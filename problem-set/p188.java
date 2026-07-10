package matin;

import java.util.Scanner;

public class p188 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S= user.nextLine();
			
			String K="";
			
			for (int x=0; x<S.length(); x++)
			{
				char C=S.charAt(x);
				char L;
				if (C<91 && C>64)
				{
					L=(char) (S.charAt(x)+32);
					K+=L;
				}
				else if (C>96 && C<123)
				{
					L=(char) (S.charAt(x)-32);
					K+=L;
				}
			}
			
			System.out.print(K);
			
		}
	}

}
