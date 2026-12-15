package mockquestions;

public class Rev11 {
	void rev(String s) {
		String[] ch=s.split(" ");
		for(int i= ch.length-1;i>=0;i--) {
			System.out.println(ch[i]);
		}
	}
public static void main(String[] args) {
	String s="hi good morning";
	System.out.println("after rev");
	Rev11 r=new Rev11();
	r.rev(s);
}

}
