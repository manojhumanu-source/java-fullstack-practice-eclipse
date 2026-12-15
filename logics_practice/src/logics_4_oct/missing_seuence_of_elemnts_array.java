package logics_4_oct;

import java.util.ArrayList;
import java.util.List;

public class missing_seuence_of_elemnts_array {
public static void main(String[] args) {
	int[] a= {2,6,9,11,13};
	List l1=new ArrayList();
	for(int x:a) {
		l1.add(x);
	}
	for(int i=a[0];i<=a[a.length-1];i++) {
		if(!l1.contains(i) ) {
			System.out.println(i);
		}
	}
}
}
