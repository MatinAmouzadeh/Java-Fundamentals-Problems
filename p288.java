package matin;

import java.util.Scanner;

public class p288 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S= ");
			String S=user.nextLine();
			
			String Return=upnep(S);
		
			System.out.print(Return);
		}
	}
	
	public static String upnep (String S)
	{
		char C;
		String Return="";
		for (int x=0; x<S.length(); x++)
		{
			int L=(int) S.charAt(x);
			if (L<=122 && L>=97)
			{
				C=(char) (L-32);
				Return+=C;
			}
			
			else if (L<=90 && L>=65)
			{
				C=(char) (L+32);
				Return+=C;
			}
		}
		return Return;
	}

}
