package matin;

import java.util.Scanner;

public class p139 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			int x;
			int i;

			System.out.print("Enter N=");
			int n=user.nextInt();

			long A[]=new long [n];

			long A1[]=new long [n];// مرکب بود
			int cA1=0; 

			for(i=0; i<n; i++)
			{
				System.out.print("Enter" + (i+1) + " = ");
				A[i]=user.nextLong();
			}

			long B[]= new long [n];//اول بود
			int cB=0;

			long C[]= new long [n];// فیبوناچی بود
			int cC=0;


			long temp;
			for(x=0 ;x<n-1 ;x++)//مرتب سازی با روش حبابی
			{
				for (i=0;i<n-1-x;i++)
				{
					if(A[i]>A[i+1])
					{
						temp=A[i];
						A[i]=A[i+1];
						A[i+1]=temp;
					}
				}
			}

			for (i=0; i<n; i++) //بخش منفی آرایه رو جدا میکنیم
			{
				if (A[i]>=0)
					break;
			}

			long a=0;
			long b=1;
			long c=1;

			int M;//تعداد مقسوم علیه های هر عضو آرایه

			for (x=i; x<n; x++)
			{
				while(c<A[x]) //شروع بخش فیبوناچی
				{
					a=b;
					b=c;
					c=a+b;
				}

				if (A[x]==0 || A[x]==1 || A[x]==c)
				{
					C[cC]=A[x];
					cC++;
				}//پایان بخش فیبوناچی

				M=0;
				for (long y=1; y<A[x]; y++)// شروع بخش اول و مرکب
				{
					if (A[x]%y==0)//مقسوم علیه
						M++;
				}
				if (M==2)
				{
					B[cB]=A[x];
					cB++;
				}
				else
				{
					A1[cA1]=A[x];
					cA1++;
				}
			}

			int Num=1;
		/*	for (i=0; Num<3; i++)//دستور چاپ
			{
				if(cB>0)
				{
					System.out.println("اول=>" + B[i]);
				}
				if (i==cB)
				{
					cB=0;
					Num++;
					i=0;
					System.out.println("------------------------");
				}
				
				if(cA1>0 && cB==0)
				{
					System.out.println("مرکب=>" + A1[i]);
				}
				if (i==cA1)
				{
					cA1=0;
					Num++;
					i=0;
					System.out.println("------------------------");
				}
				
				if(cC>0 && cB==0 && cA1==0)
				{
					System.out.println("فیبوناچی=>" + C[i]);
				}
				if (i==cC)
				{
					cC=0;
					Num++;
					System.out.println("---------End---------");
				}
			}
*/

			System.out.println("اعداد اول");
			for (i=0; i<cB; i++)
			{
				System.out.println("اول=>" + B[i]);
			}
			System.out.println("------------------------------");

			System.out.println("اعداد مرکب");
			for (i=0; i<cA1; i++)
			{
				System.out.println("مرکب=>" + A1[i]);
			}
			
			System.out.println("اعداد فیبوناچی");
			for (i=0; i<cA1; i++)
			{
				System.out.println("فیبوناچی=>" + C[i]);
			}	
		}
	}

}
