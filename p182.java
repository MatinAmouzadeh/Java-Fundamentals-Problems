package matin;

import java.util.Scanner;

public class p182 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter Char= ");
			String S=user.nextLine();
			
			char C=S.charAt(0);
			
			int K=C+32;
			
			char L=(char) K;
			
			System.out.print(L);
		}
	}

}
