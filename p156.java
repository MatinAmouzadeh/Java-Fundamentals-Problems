package matin;

public class p156 {

	public static void main(String[] args) 
	{
		int A[]=new int [20];
		int cA=0;

		
		boolean flag=true;
		
		while (cA<20)
		{
			int M=(int)(1+Math.random()*99);

			flag=true;
			for(int x=0; x<cA; x++)
			{
				if (M==A[x])
				{
					flag=false;
					break;
				}
			}
			if (flag==true)
			{
				A[cA]=M;
				cA++;
			}

		}
		
		for (int x=0; x<cA; x++)
		{
			System.out.println((1+x)+ " = "+A[x]);
		}
	}

}
