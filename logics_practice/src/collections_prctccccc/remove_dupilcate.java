package collections_prctccccc;

import java.util.Set;
import java.util.TreeSet;

public class remove_dupilcate {
	public static void main(String[] args) {
		int no=1231234567;
		Set s1= new TreeSet();
		while(no!=0) {
			int rem=no%10;
			s1.add(rem);
			no/=10;
		}
		System.out.println(s1);
	}

}
