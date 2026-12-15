package collections_prctccccc;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class dupilcate_words_in_sent {
	public static void main(String[] args) {
		String s="hi hello how hi are you";
		String[] s1=s.split(" ");
		Set s2= new LinkedHashSet();
		for(String x:s1) {
			s2.add(x);
		}
		
		System.out.println(s2);
	}

}
