package matin;

import java.util.Scanner;

public class p189 {

	public static void main(String[] args) 
	{
		Scanner user =new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S= user.nextLine();
			
			long Sum=0;
			int C=0;
			for (int x=0; x<S.length(); x++)
			{
				if ((int) S.charAt(x)<58 && (int) S.charAt(x)>47)
				{
					Sum+=(long) S.charAt(x)-48;
					C++;
				}
			}
			
			System.out.print((Sum*1.0)/C);
			
			
		}
	}

}
