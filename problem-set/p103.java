package matin;

public class p103 {

	public static void main(String[] args) 
	{
		long S=0;
		
		int A=1;
		for (int x=1; x<=100; x++)
		{
			S=S+(x*A);
			A=-A;
		}
		
		System.out.print(S);
	}

}
