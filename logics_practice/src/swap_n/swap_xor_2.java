package swap_n;

public class swap_xor_2 
{
	public static void main(String[] args) 
	{
		int a=2,b=3,c=4;
		a=a^b^c;
		b=a^b^c;
		a=a^b^c;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	

	}
}

