package matin;

import java.util.Scanner;

public class p29 {

	public static void main(String[] args) 
	{
		Scanner user=new Scanner(System.in);
		{
			
			long A[]=new long [100];
			
			
			for (int x=0; x<100; x++)
			{
				System.out.print("Enter N"+(x+1)+" = ");
				A[x]=user.nextLong();
			
			}
			long min1=A[0];
			long min2=A[1];
			boolean flag=true;
			int M=1;
			for(int x=2; x<99 && min1==min2 && flag==true ; x++)// min1 & min2
			{
				min2=A[x];
				M++;
				if(min1==A[99]) 
				{
					flag=false;
					System.out.print("ERROR");
				}
			}
			if (min2<min1)//اصلاح دو عدد
			{
				long K=min1;
				min1=min2;
				min2=K;
			}
			for(int x=M; x<100; x++)
			{
				if (A[x]<min1)
				{
					min2=min1;
					min1=A[x];
				}
				
				else if (A[x]>min1 && A[x]<min2)
				{
					min2=A[x];
				}
			}
			
			if (flag==true)
				System.out.print("min 2 = " + min2);
			
		}
	}

}
