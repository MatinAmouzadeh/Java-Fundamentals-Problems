package matin;

import java.util.Scanner;

public class p126 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			boolean flag=true;
			
			while (flag==true)
			{
				long A[]= new long [20];
				int cA=0;

				long B[]= new long [20];
				int cB=0;

				System.out.print("Enter N1 = ");
				A[0]=user.nextLong();
				long max=A[0];

				long S=A[0];

				for (int i=1; i<20; i++)
				{
					System.out.print("Enter N" + (i+1) + " = ");

					A[i]= user.nextLong();
					S=S+A[i]; //حاصل جمع

					if (A[i]> max)//تعیین max
						max=A[i];
				}

				for (int i=0; i<20; i++)//تعیین اعدادی ک از میانگین بیشترن
				{
					if(A[i]>(S*1.0/20.0)) //ریخت تو آرایه ی B
					{
						B[cB]=A[i];
						cB++;
					}
				}

				long a=0;
				long b=1;
				long c=1;

				while (c<=max)
				{
					for (int i=0; i<cB; i++)
					{
						if (B[i]== c)
						{
							flag=false;
							System.out.println(c);
						}

						if (a==0 && B[i]==0) //برای حساب کردن عدد اول سری فیبوناچی ک 0 است
						{
							flag=false;
							System.out.println(a);
						}
					}

					a=b;
					b=c;
					c=a+b;
				}

				if (flag==true)
					System.out.println("-------ERROR------");

			}
		}
	}

}
