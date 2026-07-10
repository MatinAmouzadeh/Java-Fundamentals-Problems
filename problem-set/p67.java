package matin;

import java.util.Scanner;

public class p67 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			int A[] = new int [100000];
			
			
			int M=0; // تعداد اعداد واجد شرایط 
			for (int x=0; x<5; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				long n=user.nextLong();
				
				int cA=0;
				while (n>0)
				{
					
					A[cA]= (int) n%10;
					cA++;
					n=n/10;
				}

				for (int y=0; y<cA/2; y++)
				{
					if (A[y]==A[cA-1])
					{
						M++;
					}
						else
						break;
				}
			}
			
			System.out.print(M);
		}
	}

}
