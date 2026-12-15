package vectorlisssstttt;

import java.util.Vector;

public class vector1111 {
	public static void main(String[] args) {
		Vector v1=new Vector();
		v1.add(10);
		v1.add(10.5);
		v1.add("hello");
		v1.add('A');
		v1.add(true);
		v1.add(3.25);
		v1.add(20);
		v1.remove(2);
		v1.remove(true);
		System.out.println(v1.size());
//		v1.clear();
		System.out.println(v1.isEmpty());
		System.out.println(v1.contains("hello"));
		System.out.println(v1.get(2));
		v1.set(3, "hi");
		System.out.println(v1.capacity());
		
		Vector v2=new Vector();
		v2.add(20);
		v2.add("hello");
		v2.add(10.5);
		v2.add('B');
		v2.add(true);
		System.out.println(v2);
		v1.addAll(v2);
		v1.add(2, v2);
		v1.addAll(v2);
		v1.retainAll(v2);
		System.out.println(v1);
		
		
		
	}

}
