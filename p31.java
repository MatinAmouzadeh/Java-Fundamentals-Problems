package matin;

import java.util.Scanner;

public class p31 {

	public static void main(String[] args)
	{
		Scanner user=new Scanner(System.in);
		{
			for (int y=1; y<1000; y++)
			{
				int c=0;//تعداد مقسوم علیه هر عدد
				for (int x=1; x<=y; x++)
				{
					if (y%x==0)
						c++;
				}
				if (c==2)
					System.out.println(y);
			}
		}
	}

}
