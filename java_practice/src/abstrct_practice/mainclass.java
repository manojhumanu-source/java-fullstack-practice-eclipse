package abstrct_practice;

abstract class circle1 
{
	abstract void area();

}
class circle extends circle1
{
	
	void area()
	{
		int a=10;
		double pi=3.142;
		double res=pi*a*a;
		System.out.println(res);
	}
}
class mainclass
{
	public static void main(String[] args) 
	{
		circle c1=new circle();
		c1.area();
	}
}

