package array_list_assignmrnt;

import java.util.ArrayList;
import java.util.Vector;

public class square {
	static void area(ArrayList v2) {
		for(int i=0;i<v2.size();i++) {
			int a=(int)v2.get(i);
			
			int res=a*a;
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

}}
