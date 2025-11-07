package matin;

import java.util.Scanner;

public class p132 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();

			long A[]=new long [n];
			int cA=n;

			int i;

			for ( i=0; i<n; i++) // به تعداد n عدد میگیریم
			{
				System.out.print("Enter N"+ (i+1) + " = ");
				A[i]=user.nextLong();
			}

			System.out.print("Enter M= ");
			int m=user.nextInt();

			for ( i=0; i<cA; i++) // مرور آرایه برای شیفت
			{
				
				while (A[i]==m) // اگه برابر با M بود شیفت بده
				{
					for (int k=i; k<cA-1; k++) // M را حذف کرده و شیفت می دهیم
					{
						A[k]=A[k+1];
					}
					cA--;
				}
				
				
				
			}

			for (i=0; i<cA; i++)
				System.out.println(A[i]);
		}
	}

}
