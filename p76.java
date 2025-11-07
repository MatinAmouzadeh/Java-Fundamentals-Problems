package matin;

import java.util.Scanner;

public class p76 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			long A[]= new long [100];
			int cA=0;

			int K=0;
			for (int x=0; x<100; x++) //اعداد رو گرفته و اعداد اول رو در آرایه قرار میده 
			{
				System.out.print("Enter N" + (x+1) + " = ");
				long n=user.nextLong();

				int c=0;
				for (int y=1; y<=n; y++)
				{
					if (n%y==0)
						c++;
				}
				if (c==2)
				{
					A[cA]=n;
					cA++;
				}
			}

			long a=0;
			long b=1;
			long c=1;

			int CA=cA;

			long maxArray=0;
			for (int y=0; y<CA; y++)
				if (A[y]>maxArray)
					maxArray=A[y];
			while(true)
			{
				a=b;
				b=c;
				c=a+b;
				for(int y=0; y<CA; y++)
				{
					if (A[y]==c)
						K++;

				}
				if (maxArray<c)
					break;

			}

			System.out.print(K);
		}
	}

}
