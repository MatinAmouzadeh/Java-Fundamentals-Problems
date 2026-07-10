package matin;

import java.util.Scanner;

public class p190 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();
			
			String K="";
			
			for (int x=0; x<S.length(); x++)
			{
				if ((int) S.charAt(x)>57 || (int) S.charAt(x)<48)
					K+=S.charAt(x);
			}
			
			System.out.print(K);
		}
	}

}
