package matin;

import java.util.Scanner;

public class p74 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("M*N" + "\n" + "M= ");
			long M=user.nextLong();
			System.out.print("N= ");
			long N=user.nextLong();
			
			for (int x=1; x<=N; x++)
			{
				for (int y=1; y<=M; y++)
				{
					int P=0;
					int L=(x*y);
					while(L>0)
					{
						L=L/10;
						P++;
					}
					if (P==1)
					{
						System.out.print(x*y + "   ");
					}
					if (P==2)
					{
						System.out.print(x*y + "  ");
					}
					if (P==3)
					{
						System.out.print(x*y + " ");
					}
				}
				System.out.println();
			}
		}
	}

}
