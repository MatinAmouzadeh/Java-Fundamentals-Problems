package matin;

import java.util.Scanner;

public class p6 {

	public static void main(String[] args) 
	{
		Scanner user =new Scanner (System.in);
		{
			System.out.print("Enter N1= ");
			long N1=user.nextLong();
			
			System.out.print("Enter N2= ");
			long N2=user.nextLong();
			
			long L=Math.max(N1, N2);
			
			System.out.print("Max= " + L);
		}
	}

}
