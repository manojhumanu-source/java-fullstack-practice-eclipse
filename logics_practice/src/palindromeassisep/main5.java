package palindromeassisep;

public class main5 {//check pal ignoring special chars
	
	static String reverse(String s) {
		char[] ch=s.toCharArray();
		int i=0,j=ch.length-1;
		while(i<j) {
			if(ch[i]==' ')
				i++;
			else if(ch[j]==' ')
				j--;
			else {
			char t=ch[i];
			ch[i]=ch[j];
			ch[j]=t;
			i++;j--;
			}
		}
		return(new String(ch));

}
public static void main(String[] args) {
	String s="madam!!!";
	 s=s.replaceAll("[^a-z,A-Z]", "");
	if(s.equals(reverse(s)))
		System.out.println(" palindrome");
	else
		System.out.println("not palindrome");
		
					
}}


