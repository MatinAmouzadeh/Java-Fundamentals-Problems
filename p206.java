package matin;

import java.util.Scanner;

public class p206 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S1= ");
			String S1= user.nextLine();

			System.out.print("Enter String S2= ");
			String S2= user.nextLine();

			System.out.print("Enter N= ");
			int n=user.nextInt();

			
			boolean flag;
			int x;
			for (x=n; x<S1.length()-S2.length(); x++)
			{
				flag=true;
				if (S1.charAt(x)==S2.charAt(0))
				{
					int z=x;
					for (int y=1; y<S2.length() && flag==true; y++)
					{
						if(S1.charAt(z)!=S2.charAt(y))
							flag=false;
						z++;
					}
				}
			}
			System.out.print("CharAt(" + (x) + ")");
			
		}
	}

}
