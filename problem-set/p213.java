package matin;

import java.util.Scanner;

public class p213 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S= ");
			String S=user.nextLine();
			for(int z=0; z<S.length(); z++)
			{
				for(int y=z; y<S.length(); y++)
				{
					String Return="";
					for (int x=0+z; x<=0+y; x++)
					{
						Return+=S.charAt(x);
					}

					System.out.print(Return);
					System.out.println();
				}
				System.out.println();
			}
		}
	}

}
