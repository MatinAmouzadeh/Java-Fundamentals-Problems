package matin;

import java.util.Scanner;

public class p81 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			int A[]=new int [100000];
			int cA=0;
			
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			while (n>0)//تشکیل آرایه با ارقام عدد
			{
				A[cA]=(int) (n%10);
				n=n/10;
				cA++;
			}
			int CA=cA;
			
			for (int x=0; x<CA; x++)
				if (A[x]==0)
				{
					for (int y=x; y<cA; y++)
					{
						A[x]=A[x+1];
						cA--;
					}
				}
			
			for (int x=cA-1; x>=0; x--)
				System.out.print(A[x]);
		}
	}

}
