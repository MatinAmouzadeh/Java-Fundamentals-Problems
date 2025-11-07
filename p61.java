package matin;

public class p61 {

	public static void main(String[] args) 
	{
		long a=0;
		long b=1;
		long c=1;
		int n=0;
		while(n<50)
		{
			a=b;
			b=c;
			c=a+b;
			int k=0;
			for(long x=1; x<=c; x++)
			{
				if (c%x==0)
					k++;
			}
			if (k==2)
			{
				System.out.println((n+1)+" = " + c);
				n++;
			}
		}
	}

}
