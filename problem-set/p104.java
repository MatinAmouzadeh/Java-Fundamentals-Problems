package matin;

public class p104 {

	public static void main(String[] args) 
	{
		long S=0;
		int A=1;
		
		for (int x=1; x<=99; x=x+2)
		{
			S=S+(x*A);
			A=-A;
		}
		
		System.out.print(S);
	}

}
