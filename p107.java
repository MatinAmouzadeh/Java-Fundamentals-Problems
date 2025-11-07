package matin;

public class p107 {
	
	public static void main(String[] args) 
	{
		double S=0.0;
		
		double M=20.0;
		for (int x=1; x<=20; x++)
		{
			System.out.println("x , M= "+ x + "  "+ M);
			S=S+(x/M);
			M--;
			
		}
		
		System.out.print("S= "+ S);
	}

}
