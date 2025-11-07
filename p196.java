package matin;

import java.util.Scanner;

public class p196 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();
			
			for (int x=S.length()-1; x>=0; x--)
				System.out.print(S.charAt(x));
		}
	}

}
