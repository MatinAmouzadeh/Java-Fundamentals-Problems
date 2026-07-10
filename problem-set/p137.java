package matin;

import java.util.Scanner;

public class p137 {

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();

			long A[]=new long [n];
			int cA=0;
			long B[]= new long [n];
			int cB=0;

			int i;

			for (i=0; i<n; i++) //اعداد رو میگیره
			{
				System.out.print("Enter N" + (i+1) + " = ");
				A[i]=user.nextLong();
				cA++;
			}

			for (i=0; i<n; i++) // بررسی میکنه اعضا رو 
			{
				if (A[i]>=0) //مثبت بود میزاره تو آرایه A
				{
					B[cB]=A[i];
					cB++;
					
					for (int x=i; x<cA-1; x++)
					{
						A[x]=A[x+1];
					}
					cA--;
					i--;
					n--;
				}
				
			}
			
			for (i=0; i<cA; i++)
			{
				System.out.println("A[" + i + "]= " + A[i]);
			}
			
			System.out.println("--------------------------------");
			
			for (i=0; i<cB; i++)
			{
				System.out.println("B[" + i + "]= " + B[i]);
			}


		}
	}

}
