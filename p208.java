package matin;

import java.util.Scanner;

public class p208 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S1= ");
			String S1=user.nextLine();
			System.out.print("Enter String S2= ");
			String S2= user.nextLine();
			
			boolean flag= true;
			
			if(S1.length()!=S2.length())
				flag=false;
			
			for (int x=0; x<S1.length(); x++)
			{
				int x1= (int) S1.charAt(x);
				int x2=(int) S2.charAt(x);
				if ( x1!=x2 && x1-x2!=32 && x2-x1!=32)
				{
					flag=false;
					return;
				}
			}
			
			if (flag==false)
				System.out.print("No");
			else
				System.out.print("Yes");
			
			
		}
	}

	
	/*public static int abs (int n)
	
	{
		if (n<0)
			n=-n;
		
		return n;
	}
	*/
}
