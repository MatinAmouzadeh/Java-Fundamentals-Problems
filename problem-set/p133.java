package matin;

import java.util.Scanner;

public class p133 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter N= ");
			int n=user.nextInt();
			
			long A[]= new long [n];
			int cA=0;
			
			int i;
			
			for (i=0 ; i<n; i++)
			{
				System.out.print("Enter N" + (i+1) + " = ");
				A[i]=user.nextLong();
				cA++;
			}
			
			System.out.println("P1"+"\n" + "تا" + "\n" + "P2");
			System.out.print("P1= ");
			int p1=user.nextInt();
			System.out.print("P2= ");
			int p2=user.nextInt();
			
			int L=p1-1;
			for (i=p2+1; i<=cA; i++)
			{
				A[L]=A[i-1];
				L++;
			}
			cA=cA-(p2-p1+1); // تعیین اندازه آرایه با حذف خانه های 
			
			for (i=0; i<cA; i++)
				System.out.println(A[i]);
			
		}
	}

}
