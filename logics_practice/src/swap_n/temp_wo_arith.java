package swap_n;

public class temp_wo_arith 
{
	public static void main(String[] args) 
	{
		int a=2,b=3,c=4;
		a=a*b*c;
		b=a/b/c;
		c=a/b/c;
		a=a/b/c;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);


	}
}


