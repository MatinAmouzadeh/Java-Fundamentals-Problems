package matin;

import java.util.Scanner;

public class p195 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.next();
			
			System.out.print("Enter n= ");
			int n=user.nextInt();
			
			System.out.print(S.charAt(n-1));
			
		}
	}

}
