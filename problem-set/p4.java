package matin;

import java.util.Scanner;

public class p4 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner (System.in);
		{
			System.out.print("Enter N= ");
			long N=user.nextLong();
			
			long L=Math.abs(N);
			
			System.out.print(L);
		}
	}

}
