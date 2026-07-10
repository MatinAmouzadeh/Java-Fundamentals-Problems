package matin;

import java.util.Scanner;

public class p183 {

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			System.out.print("Enter Char= ");
			String S=user.nextLine();
			
			int K= (int) S.charAt(0);
			System.out.print(K);
		}
	}

}
