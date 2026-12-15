package mockquestions;
public class pali
{
   public static String reverse(String s) {
	char[] ch=s.toCharArray();
	int i=0;
	int j=ch.length-1;
	while(i<j) {
		if(ch[i]!=ch[j]) 
		{
		return "not a palindrome";	
		}
		i++;j--;
	}
			return "palindrome";
		
	}
 
	public static void main(String[] args) {
		String s="madam";
		System.out.println(reverse(s));
	}

}
