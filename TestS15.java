package matin;

import java.util.Scanner;

public class TestS15 
{
	public static void main(String[] args) 
	{
		Scanner user= new Scanner(System.in);
		{
			System.out.print("Enter String S1= ");
			String S1= user.nextLine();
			int S1i=S1.length();

			System.out.print("Enter String S2= ");
			String S2= user.nextLine();
			int S2i=S2.length();

			System.out.print("Enter String S3= ");
			String S3= user.nextLine();
			int S3i=S3.length();

			String Return1="";
			String Return2="";
			String Return3="";

			//Max1

			long Max1=0;
			if (S1i>S2i && S1i>S3i)
				Max1=S1i;
			else if (S2i>S1i && S2i>S3i)
				Max1=S2i;
			else
				Max1=S3i;

			while (S1i!=S2i || S2i!=S3i || S1i!=S3i)//طول رشته هارو یکسان میکنه
			{
				if (S1i<S2i || S1i<S3i)
				{
					S1+=" ";
					S1i++;
				}

				if (S1i>S2i || S2i<S3i)
				{
					S2+=" ";
					S2i++;
				}
				if (S3i<S1i || S3i<S2i)
				{
					S3+=" ";
					S3i++;
				}
			}

			boolean flag1=true;
			boolean flag2=true;
			boolean flag3=true;
			
			int C1=-1;
			int C2=-1;
			int C3=-1;
			for (int x=0; x<Max1 && (flag1==true || flag2==true || flag3==true); x++)
			{
				if (flag1==true)
					C1=S1.charAt(x);
				if (flag2==true)
					C2=S2.charAt(x);
				if (flag3==true)
					C3=S3.charAt(x);
				
				if (C1 < C2 && C1 < C3)
				{
					Return1=S1;
					flag1=false;
					if (C2<C3)
					{
						Return2=S2;
						flag2=false;
						Return3=S3;
						flag3=false;
					}
					else if(C2>C3)
					{
						Return2=S3;
						flag3=false;
						Return3=S2;
						flag2=false;
					}
				}
				if (C2 < C1 && C2 < C3)
				{
					Return1=S2;
					flag2=false;
					if (C1<C3)
					{
						Return2=S1;
						flag1=false;
						Return3=S2;
						flag2=false;
					}
					else if(C1>C3)
					{
						Return2=S1;
						flag1=false;
						Return3=S3;
						flag3=false;
					}
				}

				if(C3 < C2 && C3 < C1)
				{
					Return1=S3;
					flag3=false;
					if (C2<C1)
					{
						Return2=S2;
						flag2=false;
						Return3=S1;
						flag1=false;
					}
					else if(C2>C1)
					{
						Return2=S1;
						flag1=false;
						Return3=S2;
						flag2=false;
					}
				}

			}//END for
			
			System.out.print(Return1 + " " + Return2 + " " + Return3);

		}
	}
}