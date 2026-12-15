package setsssss;


import java.util.LinkedHashSet;

public class linkedhash {
	public static void main(String[] args) {
		LinkedHashSet h1= new LinkedHashSet();
		h1.add(10);
		h1.add(20.34);
		h1.add("hello");
		h1.add('A');
		h1.add(true);
		h1.add(null);
		h1.add(10);
		h1.remove(null);
		System.out.println(h1.size());
		System.out.println(h1);
		System.out.println(h1.contains(20.34));
		System.out.println(h1.isEmpty());
		
		LinkedHashSet h2= new LinkedHashSet();
		h2.add(10);
		h2.add(20.34);
		h2.add("hello");
		h2.add('A');
		h2.add(false);
		h2.add(null);
		h2.add(10);
		h1.removeAll(h2);
		System.out.println(h1);
		h1.addAll(h2);
		System.out.println(h1);
	}

}
