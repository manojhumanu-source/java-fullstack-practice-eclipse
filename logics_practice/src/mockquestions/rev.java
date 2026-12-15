package mockquestions;

public class rev {
	static String rev1(String s){
		char[] ch=s.toCharArray();
		int i=0;
		int j=ch.length-1;
		while(i<j) {
			char t=ch[i];
			ch[i]=ch[j];
			ch[j]=t;
		
		i++;j--;
		}
		return new String(ch);
		
		
	}

	public static void main(String[] args) {
		String s="hi hello how are you";
		String[] sx=s.split(" ");
		for(int i=sx.length-1;i>=0;i--)
			System.out.print(rev1(sx[i])+" ");
	}
}
