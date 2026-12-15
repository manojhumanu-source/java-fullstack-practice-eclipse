package conversions;

public class firstchartouuper {
	public static void main(String[] args) {
		String s="hi hello how are you";
		String[] x=s.split(" ");
		for(int i=0;i<x.length;i++) {
			char ch=x[i].charAt(0);
			if(ch>='a'&&ch<='z') {
				ch=(char)(ch-32);
			
		x[i]=ch+  x[i].substring(1);
		
			}
			
		}
		System.out.println(String.join(" ",x));
		
		}
	}


