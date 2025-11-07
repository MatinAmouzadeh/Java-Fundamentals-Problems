package matin;

import java.util.Scanner;

public class p151 {

	//از آرایه ی ب برای سیو کردن اعداد با تکرار برابر استفاده میکنیم و اگه عدد ماکس تغییر کند آرایه ی ب از نو شکل میگیرد.
	
	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n= user.nextInt();
			
			long A[]= new long [n];
			int cA=n;
			
			for (int x=0; x<n; x++)//Array full
			{
				System.out.print("Enter N" + (x+1) + " = ");
				A[x]=user.nextLong();
			}
			
			long B[]= new long [n];
			int cB=0;
			
			int C=0;
			int Max=0;
			for (int x=0; x<n; x++)
			{
				C=0;
				for (int y=x; y<cA; y++)
				{
					if (A[x]==A[y])
						C++;
				}
				
				if (Max==C)
				{
					B[cB]=A[x];
					cB++;
				}
				else if(Max<C)
				{
					cB=0;
					Max=C;
					B[cB]=A[x];
					cB++;
				}
			}
			
			for (int x=0; x<cB; x++)
			{
				System.out.println(B[x]);
			}
			
		}
	}

}
