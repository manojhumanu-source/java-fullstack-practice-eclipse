package linkedlistttttt;

import java.util.LinkedList;

public class lllinkedlisssttt {
	public static void main(String[] args) {
		LinkedList l1=new LinkedList();
		l1.add(10);
		l1.add(10.5);
		l1.add("hello");
		l1.add('A');
		l1.add(true);
		l1.add(3.25);
		l1.add(20);
		l1.remove(2);
		l1.remove(true);
		System.out.println(l1.size());
		System.out.println(l1.isEmpty());
		System.out.println(l1.contains("hello"));
		System.out.println(l1.get(2));
		l1.set(3, "hi");
		
		LinkedList v2=new LinkedList();
		v2.add(20);
		v2.add("hello");
		v2.add(10.5);
		v2.add('B');
		v2.add(true);
		System.out.println(v2);
		l1.addAll(v2);
		l1.add(2, v2);
		l1.addAll(v2);
		l1.retainAll(v2);
		System.out.println(l1);
				
	}
}
