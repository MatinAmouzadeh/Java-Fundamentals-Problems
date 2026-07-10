package matin;

import java.util.Scanner;

public class p163 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter M= ");
			int m=user.nextInt();
			long A[]=new long [m];
			for (int x=0; x<m; x++)
			{
				System.out.print("Enter M" + (x+1) + " = ");
				A[x]=user.nextLong();
			}

			System.out.print("Enter N= ");
			int n=user.nextInt();
			long B[]=new long [n];
			for (int x=0; x<n; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				B[x]=user.nextLong();
			}

			long C[]= new long [n+m];
			int cC=0;

			long temp;

			boolean flag1;
			boolean flag2;
			for (int x=0; x<n || x<m; x++)
			{
				flag1=true;
				flag2=true;
				for (int y=0; y<n-x-1|| y<m-x-1; y++)
				{
					if (flag1==true)
						if(A[y]>A[y+1])
						{
							temp=A[y];
							A[y]=A[y+1];
							A[y+1]=temp;
							if (y==m-x-2)
								flag1=false;
						}

					if ( flag2==true)
						if(B[y]>B[y+1])
						{
							temp=B[y];
							B[y]=B[y+1];
							B[y+1]=temp;
							if (y==n-x-2)
								flag2=false;
						}
				}
			}

			flag1=true;
			flag2=true;
			
			int a=0;
			int b=0;
			while(a<m || b<n) //مرحله ادغام
			{

				if(m==0)
					flag1=false;
				if(n==0)
					flag2=false;

				if(flag1==true && flag2==true)
				{
					if (A[a]>B[b])
					{
						C[cC]=A[a];
						cC++;
						a++;
					}
					else if(A[a]<B[b])
					{
						C[cC]=B[b];
						cC++;
						b++;
					}
					else
					{
						C[cC]=A[a];
						cC++;
						a++;
						b++;
					}
				}
				else if(flag1==true && flag2==false)
				{
					C[cC]=A[a];
					cC++;
					a++;
				}
				else if(flag2==true && flag1==false)
				{
					C[cC]=B[b];
					cC++;
					b++;
				}
			}


			for (int x=0; x<n; x++)
				System.out.println(B[x]);
			System.out.println("-=-=-=-=-=-=-=-=-");

			for (int x=0; x<m; x++)
				System.out.println(A[x]);

			System.out.println("-=-=-=-=-=-=-=-=-");
			for (int x=0; x<cC; x++)
				System.out.println(C[x]);

		}
	}

}
