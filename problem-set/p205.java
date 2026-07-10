package matin;

import java.util.Scanner;

public class p205 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String= ");
			String S=user.nextLine();
			
			System.out.print("Enter Char= ");
			char C=user.next().charAt(0);
			
			System.out.print("Enter n= ");
			int n=user.nextInt();
			
			boolean flag=true;
			for (int x=n; x<S.length(); x++)
			{
				if (S.charAt(x)==C)
				{
					System.out.print(x);
					flag=false;
					break;
				}
			}
			
			if (flag==true)
				System.out.print(-1);
		}
	}

}
