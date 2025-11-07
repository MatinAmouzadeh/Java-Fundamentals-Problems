package matin;

import java.util.Scanner;

public class Nemune7 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();
			
			int x;
			for (x=0; S.charAt(x)==' '; x++);
			
			int y;
			for (y=S.length()-1; S.charAt(y)==' '; y--);
			
			String Return="";
			for (int z=x; z<=y; z++)
			{
				if (S.charAt(z)==' ' && S.charAt(z+1)==' ')
				{
					while(S.charAt(z+1)==' ')
						z++;
					Return+=S.charAt(z);
				}
				else
					Return+=S.charAt(z);
			}
			
			System.out.print(Return);

		}
	}

}
