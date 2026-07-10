package matin;

import java.util.Scanner;

public class p3 {

	public static void main(String[] args) 
	{
		Scanner user = new Scanner (System.in);
		{
			System.out.println("Enter N (" + "هزار تومان" + ")=");
			long n=user.nextLong();
			
			long M=n/50;
			n= n-(M*50);
			
			long H=n/10;
			n= n-(H*10);
			
			long K=n/5;
			n= n-(K*5);
			
			
			System.out.println("تا (50) هزار تومنی"+ "("+M + ")");
			System.out.println("تا (10) هزار تومنی"+ "("+H + ")");
			System.out.println("تا (5) هزار تومنی"+ "("+K+ ")");
			System.out.println("تا هزار تومنی"+ "("+n + ")");
			
		}
	}

}
