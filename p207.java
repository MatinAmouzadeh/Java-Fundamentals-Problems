package matin;

import java.util.Scanner;

public class p207 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S1= ");
			String S1=user.nextLine();
			
			System.out.print("Enter String S2= ");
			String S2= user.nextLine();
			
			boolean flag= true;
			if (S1.length()!=S2.length())
				flag=false;
			
			for(int x=0; flag==true && x<S1.length(); x++)
			{
				if (S1.charAt(x)!=S2.charAt(x))
					flag=false;
			}
			
			if (flag==true)
			{
				System.out.print("Yes");
			}
			else
				System.out.print("No");
		}
	}

}
