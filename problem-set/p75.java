package matin;

public class p75 {

	public static void main(String[] args) 
	{

		for (int x=0; x<=7; x++)
		{
			for (int y=0; y<=7; y++)
			{
				int N=0;
				int M=x*y;
				while(M>0)
				{
					M=M/10;
					N++;
				}
				if (N==1)
					System.out.print(x*y + "  ");

				if(N==2)
					System.out.print(x*y + " ");
			}
			System.out.println();
		}

	}

}
