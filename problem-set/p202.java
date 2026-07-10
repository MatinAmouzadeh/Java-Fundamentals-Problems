package matin;

import java.util.Scanner;

public class p202 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();
			
			int x=S.length()-1;
			while (S.charAt(x)==' ')
				x--;
			
			String Return="";
			for (int y=0; y<=x; y++)
			{
				Return+=S.charAt(y);
			}
			
			System.out.print(Return);
		}
	}

}
