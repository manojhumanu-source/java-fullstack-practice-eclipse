package setsssss;

import java.util.TreeSet;

public class treeeeset {
	public static void main(String[] args) {
		TreeSet t=new TreeSet();
		t.add(30);
		t.add(20);
		t.add(40);
		t.add(34);
		t.add(100);
		System.out.println(t);
		
		
		
		TreeSet t2=new TreeSet();
		t2.add(320);
		t2.add(201);
		t2.add(410);
		t2.add(134);
		t2.add(1020);
		System.out.println(t2);
		System.out.println(t.size());	
		System.out.println(t2.size());
		t.addAll(t2);
		System.out.println(t);
		t.removeAll(t2);
		System.out.println(t);
		System.out.println(t.isEmpty());
		System.out.println(t.contains(23));
		System.out.println(t.contains(100));
		
		
	}

}
