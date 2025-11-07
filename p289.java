package matin;

import java.util.Scanner;

public class p289 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S1= ");
			String S1=user.nextLine();
			
			System.out.print("Enter String S2= ");
			String S2=user.nextLine();
			
			String Return= Remove2(S1 , S2);
			
			System.out.print(Return);
		
		}
	}
	
	public static String Remove2 (String S1 , String S2)
	{
		String Return="";
		
		for (int x=0; x<S1.length(); x++)
		{
			if (S1.charAt(x)==S2.charAt(0))
			{
				for (int y=1; y<S2.length(); y++)
				{
					x++;
					if (S1.charAt(x+1)!=S2.charAt(y))
					{
						break;
					}
				}
			}
				
		}
		
		
		return Return;
	}

}
