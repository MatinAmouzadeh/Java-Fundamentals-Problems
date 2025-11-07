package matin;

public class p108 {

	public static void main(String[] args) 
	{
		double F=1.0;
		double S=1.0;
		int A=-1;
		for (int x=2; x<=100; x++)
		{
			System.out.println(x +"!= " + F*(x));
			F=F*(x);
			S=((1.0/F)*A)+S;
			A=-A;
			
		}
		
		System.out.print(S);
	}

}
