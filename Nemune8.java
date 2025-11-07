package matin;

import java.util.Scanner;

public class Nemune8 {

	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.println("Enter String S1= ");
			String S1= user.nextLine();
			
			System.out.println("Enter String S2= ");
			String S2= user.nextLine();
			
			int c=0; //تعداد تکرار اس دو
			for (int x=0; x<=S1.length()-S2.length(); x++)
			{
				boolean flag=true;
				int y=x;
				if (S2.charAt(0)==S1.charAt(x))
				{
					for (int z=1; z<S2.length() && flag== true; z++)
					{
						if (S1.charAt(y+1)!=S2.charAt(z))
							flag=false;
						y++;
					}
					
					if (flag==true)
						c++;
				}
			}
			System.out.println(c);
			
		}
	}

}
