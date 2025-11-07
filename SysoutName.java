package matin;

public class SysoutName {

	public static void main(String[] args) 
	{
		Name PrintName = new Name();
		PrintName.SysoutName();
		
		LastName PrintLastName = new LastName();
		PrintLastName.SysoutLastName();
	}

}

class Name
{
	public void SysoutName()
	{
		System.out.println("اسمتو بنویس");
	}
}

class LastName
{
	public void SysoutLastName()
	{
		System.out.println("فامیلیتو بنویس");
	}
}


