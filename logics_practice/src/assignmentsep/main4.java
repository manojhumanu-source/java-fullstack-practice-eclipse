package assignmentsep;

 class main4 {
	public static String rev(String s) {
		char[] ch=s.toCharArray();
		int i=0,j=ch.length-1;
		while(i<j) {
			char t=ch[i];
			ch[i]=ch[j];
			ch[j]=t;
		
		i++;j--;
		}
	return new String(ch);
	}
public static void main(String[] args)
{
	String s="Java Is Word";
	String[] s1=s.split(" ");
	s1[0]=rev(s1[0]);
	for(int i=0;i<s1.length;i++) {
		System.out.print(s1[i]+" ");
	}
}

}