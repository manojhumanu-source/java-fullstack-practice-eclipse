package collections_prctccccc;

import java.util.LinkedHashSet;
import java.util.Set;

public class duplicate_chars_set {
	public static void main(String[] args) {
		String s="abacdbcd";
		char[] ch= s.toCharArray();
		Set s1=new LinkedHashSet();
		for(char x:ch) {
			s1.add(x);
		}
		System.out.println(s1);
	}

}
