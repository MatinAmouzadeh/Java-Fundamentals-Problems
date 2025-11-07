package matin;

import java.util.Scanner;

public class Nemune6 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S= ");
			String S=user.nextLine();
			
			int n=1;
			for (int x=0; x<S.length(); x++)
			{
				if (S.charAt(x)==' ')
					n++;
			}
			
			String A[]= new String [n];
			int cA=0;
			S+=" ";
			for (int x=0; x<S.length(); x++)
			{
				String Return="";
				while (S.charAt(x)!=' ')
				{
					Return+=S.charAt(x);
					x++;
				}
				for (int y=0; y<cA; y++)
				{
					if (A[y].equals(Return))
						System.out.println(Return);
				}
				A[cA]=Return;
				cA++;
			}
			                                                                
		}
	}

}
