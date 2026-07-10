package matin;

public class Nemune3 {

	public static void main(String[] args) 
	{
		int A=1;
		int n=0; //شماره شکل
		double f;
		double p;
		double K=1;
		
		double S=0;
		while (K>0.0000001)
		{
			n++;
			
			f=1;
			for (int x=1; x<=n; x++)
			{
				f*=x;
			}
			
			p=1;
			for (int x=1; x<=n; x++)
			{
				p*=n;
			}
			
			K=(f*1.0)/p;
			S+=(K*A);
			
			A=-A;
			
		}
		System.out.print(S);
	}

}
