package matin;

public class p155 {

	public static void main(String[] args) 
	{
		int A[]= new int [20];
		
		for (int x=0; x<20; x++)
		{
			A[x]=(int) (1+Math.random()*99);
		}
		
		for (int x=0; x<20; x++)
			System.out.println(A[x]);
	}

}
