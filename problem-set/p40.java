package matin;

public class p40 {

	public static void main(String[] args) 
	{
		int x=0;
		int K=0;
		for (x=1;K!=50; x++)
		{
			int c=0;
			for (int y=1; y<=x; y++)
			{
				if(x%y==0)
					c++;
			}
			if (c==2)
				K++;
		}
		System.out.print(x-1);
	}

}
