package matin;

import java.util.Scanner;

public class Nemune4 {

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n= user.nextInt();

			long S=0;
			int K=0;
			for (int x=0; x<n; x++)
			{
				System.out.println("Enter" + (x+1) + " = ");

				long M=user.nextLong();
				int c=0;
				for(int y=1; y<=M; y++)
				{
					if (M%y==0)
						c++;
				}
				if (c==2)
				{
					S+=M;
					K++;
				}
			}
			
			System.out.println((S*1.0)/K);
		}
	}

}
