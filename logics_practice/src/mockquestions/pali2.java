package mockquestions;

public class pali2 
{
	static String reverse(String s) {
		char[] ch=s.toCharArray();
		int i=0;int j=ch.length-1;
		while(i<j) {
			if(ch[i]!=ch[j]) 
			{
				return "not palindrome";
			}
			i++;j--;
		}
		return "palindrome";
		
	}
public static void main(String[] args) {
	String s="mam";
	
	System.out.println(reverse(s));
	
	
}
}
