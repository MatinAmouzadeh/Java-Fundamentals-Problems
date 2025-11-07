package matin;

import java.util.Scanner;

public class p143 {

	public static void main(String[] args) 
	{
		Scanner user =new Scanner (System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();

			long A[]= new long [100000];
			int cA=0;
			long M;
			
			for (int i=0; i<n; i++) //گرفتن عدد
			{
				System.out.print("Enter  N" + (i+1) + " = ");
				A[cA]=user.nextLong();
				M=A[cA];
				cA++;
				
				for (int x=1; x<=M; x++) //مقسوم علیه های آن رو مشخص میکند
				{
					if(M%x==0)
					{
						A[cA]=x;
						cA++;
					}
				}
			}
			
			for (int i=0; i<cA; i++)
			{
				System.out.print(A[i] + "   ");
			}

		}

	}

}
