package matin;

import java.util.Scanner;

public class p134 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			long A[]= new long [10];
			
			int i;
			
			for (i=0; i<10; i++)//10 عدد رو میگیره
			{
				System.out.print("Enter N" + (i+1)+ " = ");
				A[i]=user.nextLong();
				
			}
			
			long temp; //برای سیو اعداد
			
			for (int x=0; x<3; x++)
			{
				temp= A[9];
				for (i=0; i<9; i++)
				{
					A[9-i]=A[8-i];
					
				}
				A[0]=temp;
				
			}
			
			for (i=0; i<10; i++)
			{
				System.out.print(A[i] + "  ");
			}
		}
	}

}
