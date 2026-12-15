package array_list_assignmrnt;

import java.util.ArrayList;

public class rectangle {
	static void area(ArrayList v2) {
	for(int i=0;i<v2.size()-1;i++) {
		int w=(int)v2.get(i);
		int h=(int)v2.get(i+1);
		int res=w*h;
		System.out.println(res);
	}
}
public static void main(String[] args) {
	ArrayList v1=new ArrayList();
	v1.add(10);
	v1.add(20);
	v1.add(30);
	v1.add(40);
	area(v1);
}
}
