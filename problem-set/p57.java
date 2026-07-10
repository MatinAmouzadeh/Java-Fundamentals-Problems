package matin;

import java.util.Scanner;

public class p57 
{

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N1= ");
			long n1=user.nextLong();
			
			System.out.print("Enter N2= ");
			long n2=user.nextLong();
			
			boolean flag=true;
			for (long x=n1; x>=0; x--)
				if (n1%x==0)
				{
					if(n2%x==0)
					{
						System.out.print(x);
						flag=false;
						break;
					}
				}
			if (flag==true)
				System.out.print("ERROR");
		}
	}

}
