package collections_prctccccc;

import java.util.Set;
import java.util.TreeSet;

public class sort_remove_duplicates {
	public static void main(String[] args) {
		int[] a= {7,8,9,10,10,23,23};
		Set s1= new TreeSet();
		for(int x:a) {
			s1.add(x);
		}
		System.out.println(s1);
	}

}
