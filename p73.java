package matin;

import java.util.Scanner;

public class p73 
{

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{	
			System.out.print("کدوم شکل رو میخوای عزیزم؟");
			int A=user.nextInt();
			
			while(A>6) //مطمئن میشیم عدد رو داده
			{
				System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*");
				System.out.println("شماره شکل اشتباه بود ک" + "\n" + "دوباره میپرسم راستشو بگو" );
				System.out.print("کدوم شکل رو میخوای عزیزم؟");
				A=user.nextInt();
			}
			
			System.out.print("چند سطر میخوای؟");
			long n=user.nextLong();
			
			if (A==1) // الگو اول
			{
				for (int x=1; x<=n; x++) //تعداد سطر
				{
					for(int y=1; y<=x; y++) // تعداد ستاره در هر سطر
						System.out.print("*");
				
					System.out.print("\n");
				}
			}
			
			else if (A==2)// الگو دوم
			{
				for(int x=1; x<=n; x++)//تعداد سطر
				{
					for (long y=n-x; y>=1; y--)//فاصله ها
						System.out.print(" ");
					
					for(int y=1; y<=x; y++)
						System.out.print("*");
					
					System.out.print("\n");
				}
			}
			
			else if (A==3)
			{
				for(int x=1; x<=n; x++)//تعداد سطر
				{
					for (long y=(n/2); y>=1; y=y-2)//فاصله ها
						System.out.print(" ");
					
					for(int y=1; y<=(2*x)-1; y++)
						System.out.print("*");
					
					System.out.print("\n");
				}
			}
			
			else if (A==4)
			{
				
			}
			
			else if (A==5)
			{
				
			}
			
			else if (A==6)
			{
				
			}
			
			
		}
	}

}
