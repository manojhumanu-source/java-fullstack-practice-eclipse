package conversions;

public class rev111 {
	static String rev1(String s) {
		char[] ch=s.toCharArray();
		int i=0,j=ch.length-1;
		while(i<j) {
			char t=ch[i];
			ch[i]=ch[j];
			ch[j]=t;
		}
		i++;j--;
		
	return new String(ch);
	}
	public static void main(String[] args) {
		String s="hello";
		char first=(char)(s.charAt(0)-32);
		char last=(char)(s.charAt(s.length()-1)-32);
		System.out.println(first+rev1(s.substring(1,s.length()-1)+last));
	}
}
