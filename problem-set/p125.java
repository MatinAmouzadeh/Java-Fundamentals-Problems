package matin;

import java.util.Scanner;

public class p125 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			long A[]= new long [20];
			int cA=0;
			double S=0.0;

			for (int i=0; i<20; i++)//اعداد رو گرفته و اعداد اول را در آرایه قرار میده 
			{
				System.out.print("Enter N"+(i+1)+ " = ");

				long n=user.nextLong();
				S=S+n;
				int K=0;
				for (long x=1; x<=n; x++)
				{
					if(n%x==0)
						K++;
				}
				if (K==2)
				{
					A[cA]=n;
					cA++;
				}	
			}

			for (int i=0; i<cA; i++)
				if (A[i]>(S/20.0))
					System.out.println(A[i]);



		}
	}

}
