package matin;

import java.util.Scanner;

public class p199 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();
			
			System.out.print("Enter N= ");
			int n=user.nextInt();
			
			String Return="";
			for (int x=0; x<n; x++)
			{
				Return+=" ";
			}
			Return+=S;
			
			System.out.print(Return);
		}
	}

}
