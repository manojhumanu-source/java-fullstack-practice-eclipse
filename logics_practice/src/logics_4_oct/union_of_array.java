package logics_4_oct;

import java.util.LinkedHashSet;
import java.util.Set;

public class union_of_array {
public static void main(String[] args) {
	Set s1= new LinkedHashSet();
	int[] a1= {1,2,3,4,5},a2= {3,4,5,6};
	for(int x:a1) {
		s1.add(x);
	}
	for(int y:a2) {
		s1.add(y);
	}
	System.out.println(s1);
}
}
