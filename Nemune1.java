package matin;

import java.util.Scanner;

//یک عدد بگیرد میانگین مقسوم علیه های زوج را چاپ کند
public class Nemune1 {

	public static void main(String []args)
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.println("Enter N= ");
			int n=user.nextInt();
			
			long S=0;
			int c=0;
			
			for (int x=1; x<=n; x++)
			{
				if (n%x==0 && x%2==0)
				{
					S+=x;
					c++;
				}
			}
			System.out.print((S*1.0)/c);
		}
	}
	
}
