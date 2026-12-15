package switch_assig;

public class s5 
{
	public static void main(String[] args) 
	{
		int a=10;
		int b=5;
		char oper='+';
		int res=0;
		switch(oper)
		{
		case '+': res=a+b;
			 System.out.println(res);
			 break;

	       case '-': res=a-b;
			 System.out.println(res);
			 break;

		case '*': res=a*b;
			 System.out.println(res);
			 break;
	        
		case '/': res=a/b;
			 System.out.println(res);
			 break;

	       case '%': res=a%b;
			 System.out.println(res);
			 break;

	      default: System.out.println("inavlid input");
	      }
	 }
}


