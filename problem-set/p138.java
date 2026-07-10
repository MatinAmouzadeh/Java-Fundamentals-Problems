package matin;

import java.util.Scanner;

public class p138 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();
			int i;
			
			long A[]= new long [n];
			int cA=0;
			
			long B[]= new long [n];
			int cB=0;
			
			for (i=0; i<n; i++) //اعداد رو گرفته و در آرایه قرار میده
			{
				System.out.print("Enter N" + (i+1) + " = ");
				A[i]=user.nextLong();
				cA++;
			}
			
			long x;
			
			for (i=0; i<n; i++) //تست اعداد گرفته شده
			{
				boolean flag=true;
				if(A[i]<0)
					flag=false;
				int c=0;
				for (x=1; x<=A[i] && flag==true; x++)//مقسوم علیه های عدد رو حساب میکنه
				{
					if (A[i]%x==0)
						c++;
				}
				
				if (c==2) //اگه اول بود بزاره تو آرایه ی B
				{
					B[cB]=A[i];
					cB++;
					
					for (x=i; x<cA-1; x++)
					{
						A[i]=A[i+1];
					}
					
					i--;
					n--;
					cA--;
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
