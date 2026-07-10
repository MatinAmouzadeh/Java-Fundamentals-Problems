package matin;

import java.util.Scanner;

public class p203 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();
			int x;
			for(x=0; S.charAt(x)==' '; x++);
			
			int z;
			for (z=S.length()-1; S.charAt(z)==' '; z--);
			
			String Return="";
			for (int y=x; y<=z; y++)
				Return+=S.charAt(y);
			
			System.out.print(Return);
			
		}
	}

}
