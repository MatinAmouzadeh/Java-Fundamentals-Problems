package matin;

import java.util.Scanner;

public class p200 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S= user.nextLine();
			
			System.out.println("N1...N2");
			System.out.print("Enter N1= ");
			int n1=user.nextInt();
			
			System.out.print("Enter N2= ");
			int n2=user.nextInt();
			
			String Return="";
			for (int x=n1; x<=n2; x++)
			{
				Return+=S.charAt(x-1);
			}
			
			System.out.print(Return);
		}
	}

}
