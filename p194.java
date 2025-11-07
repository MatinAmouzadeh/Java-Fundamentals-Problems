package matin;

import java.util.Scanner;

public class p194 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			String S=user.next();
			while(S.length()>10)
			{
				System.out.println("ERROR");
				System.out.print("Enter N again= ");
				S=user.next();
			}

			
			int C;
			for (int x=0; x<S.length(); x++)
			{
				C= ((int) S.charAt(x))-48;
				System.out.print(C);
			}
		}
	}

}
