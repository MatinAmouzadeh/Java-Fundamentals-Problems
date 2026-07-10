package matin;

import java.util.Scanner;

public class p197 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();

			String Return= "";
			int C;
			for (int x=0; x<S.length(); x++)
			{
				if ((int) S.charAt(x)<91 && (int) S.charAt(x)>64)
				{
					C=(int) S.charAt(x)+32;
					Return+=(char) C;
				}
				else
					Return+=S.charAt(x);
			}

			System.out.print(Return);
		}
	}

}
