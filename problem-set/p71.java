package matin;

import java.util.Scanner;

public class p71 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			long n=user.nextLong();
			
			long S=0;
			int N=0;
			for (int x=1; x<=n; x++)//مقسوم علیه ها 
			{
				if (n%x==0)
				{
					int M=0;
					for (int y=1; y<=x; y++)//بررسی اول بودن
					{
						if (x%y==0)
							M++;
					}
					if (M==2)
					{
						S=S+x;
						N++;
					}
				}
			}
			
			System.out.print((S*1.0)/N);
			
			
				
		}
	}

}
