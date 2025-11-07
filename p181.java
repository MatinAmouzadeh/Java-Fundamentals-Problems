package matin;

import java.util.Scanner;

public class p181 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter Char= ");
			String S=user.nextLine();
			
			char K=S.charAt(0);
			
			int k=K-32;
			
			char L=(char) k;
			
			System.out.print(L);
		}
	}

}
