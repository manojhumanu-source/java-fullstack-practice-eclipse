package logics_4_oct;

import java.util.LinkedHashSet;
import java.util.Set;

public class intersection_of_array_elements {
public static void main(String[] args) {
	int[] a1= {1,2,3,5,4,4},a2= {3,3,4,5,5,6};
	Set s1= new LinkedHashSet();
	for(int x:a1) {
		s1.add(x);
	}
	Set s2=new LinkedHashSet();
	for(int y:a2) {
		if(s1.contains(y)) {
			s2.add(y);
		}
	}
	System.out.println(s2);
}
}
