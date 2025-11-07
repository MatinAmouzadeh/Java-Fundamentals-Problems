package matin;

public class p72 {

	public static void main(String[] args) 
	{
			
			int A[]=new int [100000];
			
			long a=3;
			long b=5;
			long c=8;
			
			boolean flag=true;
			
			while (flag==true) //فیبوناچی رو ادامه میده
			{
				a=b;
				b=c;
				c=a+b;
				int cA=0;
				
				long C1=c;
				long C=c;//عدد رو حفظ کنیم
				for (int x=0; C>0; x++)
				{
					A[x]=(int) C%10; 
					C=C/10;
					cA++;
				}
				
				int i;
				
				for (i=cA-1; i>=0; i--)
				{
					if (C1%10!=A[i])
						break;
					C1=C1/10;
					
				}
				
				if(i==-1)
					flag=false;
				
			}
			
			System.out.print(c);
		}
}
