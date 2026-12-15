package palindromeassisep;

public class main3 {//check pal ignoring case
	static String reverse(String s) {
		char[] ch=s.toCharArray();
		int i=0,j=ch.length-1;
		while(i<j) {
			char t=ch[i];
			ch[i]=ch[j];
			ch[j]=t;
			i++;j--;
		}
		return(new String(ch));
}
	public static void main(String[] args) {
		String s="Madam";
		if(s.equalsIgnoreCase(reverse(s)))
			System.out.println(" palindrome");
		else
			System.out.println("not palindrome");
}}
