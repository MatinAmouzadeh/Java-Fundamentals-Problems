package matin;

public class p78 {

	public static void main(String[] args) 
	{
		for (int x=1; x<=1000; x++)
		{
			boolean flag=true;
			for (int y=1; y*y<=x && flag==true; y++)
			{
				if (y*y==x)
				{
					System.out.println(x + " = "+ y + "^2");
					flag=false;
				}
			}
		}
	}

}
