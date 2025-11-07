package matin;

import java.util.Scanner;

public class p63 
{

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			int M=0;//تعداد اعداد واجد شرایط
			
			long a=0;
			long b=1;
			long c=1;
			
			for (int x=0; x<100; x++)
			{
				System.out.print("Enter N"+ (x+1) + " = ");
				long n=user.nextLong();
				
				if (n==0||n==1)
					M++;
				
				while(c<=n)
				{
					a=b;
					b=c;
					c=a+b;
					
					if (c==n)
						M++;
				}
				
				System.out.print(M);
			}		
						
		}
	}

}
