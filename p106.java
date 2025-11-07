package matin;

public class p106 {

	public static void main(String[] args) 
	{
		double S=1.0;
		double F=1.0;
		for (int x=2; x<=100; x++)
		{
			System.out.println(x +"!= " + F*(x));
			F=F*(x);
			S=(1.0/F)+S;
			
		}
		System.out.print(S);
	}

}
