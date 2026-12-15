package array_list_assignmrnt;

import java.util.ArrayList;

public class circle {
	static void area(ArrayList l2) {
		for (int i = 0; i < l2.size(); i++) {
			int r=(int)l2.get(i);
			double res=3.142*r*r;
			System.out.println(res);
		}
	}
	public static void main(String[] args) {
		
	
	ArrayList l1= new ArrayList();
	l1.add(10);
	l1.add(23);
	l1.add(24);
	l1.add(67);
	l1.add(34);
	area(l1);
}
}