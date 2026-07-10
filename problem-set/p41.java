package matin;

public class p41 {

	public static void main(String[] args) 
	{
		long a=0;
		long b=1;
		int K=2;
		
		System.out.println(a+ "\n"+ b);
		
		while(K<50)
		{
			long c=a+b;
			a=b;
			b=c;
			K++;
			System.out.println(K + "=" +c);
		}
	}

}
