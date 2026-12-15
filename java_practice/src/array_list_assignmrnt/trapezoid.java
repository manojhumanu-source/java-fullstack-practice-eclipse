package array_list_assignmrnt;

import java.util.ArrayList;


public class trapezoid {
	static void area(ArrayList v2) {
		for(int i=0;i<v2.size()-1;i++) {
	int a=(int)v2.get(i);
	int b=(int)v2.get(i+1);
	int h=(int)v2.get(++i);
	double res=0.5*a+b*h;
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