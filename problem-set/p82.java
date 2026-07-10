package matin;

import java.util.Scanner;

public class p82 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long a=user.nextLong();
			
			int A[]= new int [100000];
			int cA=0;
			
			long B; //خارج قسمت 
			long R=0;
			while (a>0)
			{
				B=a/2;
				R=a-(B*2);
				a=B;
				A[cA]=(int) R;
				cA++;
			}
			
			
			for (int x=cA-1; x>=0; x--)
				System.out.print(A[x]);
		}
	}

}
