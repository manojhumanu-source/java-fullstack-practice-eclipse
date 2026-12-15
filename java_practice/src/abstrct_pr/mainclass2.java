package abstrct_pr;
abstract class juice_shop1
{
	abstract void apple();
	abstract void mango();
}
abstract class jars extends juice_shop1
{
	void apple(){
		System.out.println("apple juice");
	}
}
	class jara extends jars
	{
		void mango()
		{
		System.out.println("mango juice");
		}
	}


public class mainclass2 
{
	public static void main(String[] args)
	{
	jara j1=new jara();
	j1.apple();
	j1.mango();
	}
}
