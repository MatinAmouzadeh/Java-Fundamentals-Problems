package matin;

import java.util.Scanner;

public class p201 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();
			
			String Return= "";
			
			int x=0;
			while(S.charAt(x)==' ')
			{
				x++;
			}
			
			for (int y=x; y<S.length(); y++)
			{
				Return+=S.charAt(y);
			}
			System.out.print(Return);
		}
	}

}
