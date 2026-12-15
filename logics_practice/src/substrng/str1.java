package substrng;

public class str1 
{
	static String reverse(String s)
	{
		char[] ch=s.toCharArray();
		int i=0,j=ch.length-1;
		while(i<j){
			char t=ch[i];
			ch[i]=ch[j];
			ch[j]=t;
			i++;j--;
		}
		return new String(ch);
	}
	public static void main(String[] args) 
	{
		String s="MethodOverloading";
		System.out.println(s.substring(0,2));
		System.out.println(s.substring(0,4));
		System.out.println(s.substring(0,6));
		System.out.println(s.substring(3,6));
		System.out.println(s.substring(6,10));
		System.out.println(s.substring(6,14));
		System.out.println(s.substring(10));
		System.out.println(s.substring(13));
		String first=s.substring(0,6);
		String last=s.substring(6);
		System.out.println(reverse(first)+last);
		System.out.println(first+reverse(last));
	}
}



