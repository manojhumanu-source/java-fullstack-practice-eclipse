package conversions;

public class letterrev {
	public static void main(String[] args)
	{
		
	
	//convert first letter of word  to uppercase by using conversion
	String s="hello";
	char[] ch=s.toCharArray();
	int a1=ch[0];
	ch[0]=((char)(a1-32));
	System.out.println(new String(ch));
	
	
	
	//convert first and last to uppercase by using conversion
	String s1="hello";
	char first=(char)(s1.charAt(0)-32);
	char last=(char)(s1.charAt(s1.length()-1)-32);
	System.out.println(first+s1.substring(1,s1.length()-1)+last);
	System.out.println(last+s1.substring(1,s1.length()-1)+first);
	
	
	}
}
