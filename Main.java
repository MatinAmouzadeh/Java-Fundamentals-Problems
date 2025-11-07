package matin;

public class Main 
{

	public static void main(String[] args) 
	{
		int A=1000; 
		long Sum=0;
		for(int B=1; B<=A; B=B+1)
		{
			Sum=Sum+B;
		}
		System.out.print((Sum*1.0)/1000);
	}

}
