package revsentenc;

public class reverse_sentence {
	public static void main(String[] args) {
		String s="hi hello how are you";
		String[] x=s.split(" ");
		for(int i=x.length-1;i>=0;i--) {
			System.out.print(x[i]+" ");
		}
	}

}
