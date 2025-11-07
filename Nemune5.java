package matin;

import java.util.Scanner;

public class Nemune5 {

	public static void main(String[] args) 
	{
		Scanner user = new Scanner(System.in);
		{
			System.out.println("Enter String S= ");
			String S= user.nextLine();
			
			int Max=-1;
			for (int x=0; x<S.length()-1; x++)
			{
				if (S.charAt(x)=='^')
				{
					String Return="";
					while((int)S.charAt(x+1)>48 && (int)S.charAt(x+1)<=57)
					{
						char A=S.charAt(x+1);
						Return+=A;
						x++;
					}
					
					int K=Integer.parseInt(Return);
					if (K>Max)
						Max=K;
				}
			}
			
			System.out.println(Max);
		}
	}

}
