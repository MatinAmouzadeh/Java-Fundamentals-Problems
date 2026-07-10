package matin;

import java.util.Scanner;

public class p84 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N1= ");
			long n1=user.nextLong();

			System.out.print("Enter N2= ");
			long n2= user.nextLong();

			int M1=0;//تعداد ارقام n1
			int M2=0;//تعداد ارقام n2

			boolean flag=true;

			long N1=n1;
			long N2=n2;

			long S1=0; //تبدیل شده ی عدد با مبنا 8 به 10
			long S2=0; //تبدیل شده ی عدد با مبنا 8 به 10

			while (N1>0)//تعداد ارقام
			{
				N1=N1/10;
				M1++;
			}
			while (N2>0)//تعداد ارقام
			{
				N2=N2/10;
				M2++;
			}

				long p=1;
				for (int x=0; x<M1 ; x++)//توان هر رقم برای عدد 8
				{
					p=p*8;
					S1=((n1%10) * p) + S1;
					n1=n1/10;
				}
				
				p=1;
				for (int x=1; x<M2; x++)//توان هر رقم برای عدد 8
				{
					for (int y=1; y<x; y++)
					{
						p=p*8;
					}
					S2=((n2%10) * p) + S2;
					n2=n2/10;
				}
				
			
			System.out.print("S1 = " + S1);

			System.out.print("S2 = " + S2);



		}
	}

}
