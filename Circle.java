package matin;

public class Circle {

	/*public static void main(String[] args) 
	{
		boolean flag=true;
		for(int x=-25; flag==true && x<=25; x++)
		{
			for(int y=-25; y<=25; y++)
			{
				int N=(x*x)+(y+y);
				double V=Radikal(N);
				if(V==-1)
				{
					System.out.println("ERROR");
					flag=false;
					break;
				}
				else
				{
					if(y<=V)
						System.out.print("*");
					else
						System.out.print(" ");
				}
				System.out.println();
			}
		}
	}

	public static double Radikal(int x) 
	{
		for(double b=0.0; b<=x; b=b+0.000000000001)
		{
			if(b*b==x)
			{
				return b;
			}
		}
		return -1;
	}*/

	public static void main(String[] args) 
	{
		for(int y=-25; y<=25; y++)
		{
			for(int x=-25; x<=25; x++)
			{
				double V=Math.sqrt((x*x)+(y*y));
				if(V<25)
					System.out.print("*");
				else
					System.out.print(" ");
			}
		}
	}


}
