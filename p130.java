package matin;

import java.util.Scanner;

public class p130 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long a=user.nextLong();
			
			int A[]= new int [100000];
			int cA=0;
			
			long b; //خارج قسمت 
			
			long r=0;
			
			
			while(a>0)
			{
				b=a/2;
				r=a-(b*2);
				A[cA]=(int)r;
				cA++;
				a=b;
			}
			
			for (int i=cA-1; i>=0; i--)
				System.out.print(A[i]);
			
			
		}
	}

}
