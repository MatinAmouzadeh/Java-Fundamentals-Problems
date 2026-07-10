package matin;

import java.util.Scanner;

public class p193 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S= ");
			String S=user.nextLine();
			
			int L=(int)(S.charAt(0)-32);
			
			char Upper= (char) L;
			
			String Return= "";
			Return+=Upper;
			
			for(int x=1; x<S.length(); x++)
			{
				Return+=S.charAt(x);
			}
			
			System.out.print(Return);
		}
	}

}
