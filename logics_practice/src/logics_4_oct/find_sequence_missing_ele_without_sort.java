package logics_4_oct;

import java.util.ArrayList;
import java.util.List;

public class find_sequence_missing_ele_without_sort {
public static void main(String[] args) {
	int a[]= {15,6,10,1,13,2};
	int min=a[0],max=a[0];
	List l1= new ArrayList();
	for(int x:a) {
		if(min>x)
			min=x;
		if(max<x)
			max=x;
		l1.add(x);
	}
	for(int i=min;i<=max;i++) {
		if(!l1.contains(i)) {
			System.out.println(i);
		}
	}
}
}
