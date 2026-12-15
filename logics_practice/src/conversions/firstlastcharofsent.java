package conversions;

public class firstlastcharofsent {
	
		public static void main(String[] args) {
			String s="hi hello how are you";
			String[] x=s.split(" ");
			for(int i=0;i<x.length;i++) {
			char first=(char) (x[i].charAt(0)-32);
			char last=(char) (x[i].charAt(x[i].length()-1)-32);
			
			
			
			System.out.print(first+x[i].substring(1,x[i].length()-1)+last+" ");
		}

		}}


