package reverse;
import java.util.Scanner;

public class rev1 
{
	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter string");
		String s=sc.nextLine();
		String res="";
		for(int i=s.length()-1;i>=0;i--)
		{
			res=res+s.charAt(i);
		}
		System.out.println(res);
		sc.close();
	}
}



