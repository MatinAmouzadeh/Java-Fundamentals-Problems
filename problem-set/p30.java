package matin;

import java.util.Scanner;

public class p30 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			long A[]= new long [100];
			
			for (int x=0; x<100; x++)
			{
				System.out.print("Enter N" + (x+1) + " = ");
				A[x]=user.nextLong();
			}
			
			long max1=A[0];
			long max2=A[1];
			boolean flag=true;
			int M=1;
			for(int x=2; x<99 && max1==max2; x++)// max1 & max2
			{
				max2=A[x];
				M++;
				if(max1==A[99]) 
				{
					flag=false;
					System.out.print("ERROR");
				}
			}
			
			if (max2>max1)//اصلاح دو عدد
			{
				long K=max1;
				max1=max2;
				max2=K;
			}
			
			for (int x=2; x<100; x++)
			{
				if (A[x]>max1)
				{
					max2=max1;
					max1=A[x];
				}
				
				else if (A[x]<max1 && A[x]>max2)
					max2=A[x];
			}
			
			if (flag==true)
				System.out.print("Max2 = " + max2);
			
		}
	}

}
