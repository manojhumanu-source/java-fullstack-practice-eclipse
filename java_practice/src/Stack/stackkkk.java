package Stack;

import java.util.Stack;

public class stackkkk {
	public static void main(String[] args) {
		Stack s1=new Stack();
		s1.add(10);
		s1.add(20.5);
		s1.add("hello");
		s1.add("heello");
		s1.add(1,true);
		s1.add('A');
		s1.push(50);
		System.out.println(s1);
		s1.pop();
		System.out.println(s1.capacity());
		System.out.println(s1.size());
		System.out.println(s1.isEmpty());
		s1.get(2);
		System.out.println(s1.contains('A'));
		Stack s2=new Stack();
		s2.add(10);
		s2.add(20.5);
		s2.add("hello");
		s2.add("heelhhhhlo");
		s2.add(1,true);
		s2.add('b');
		s2.push(500);
		s1.addAll(s2);
		s1.addAll(2, s2);
		s2.remove(2);
		s1.removeAll(s2);
		System.out.println(s1);
		System.out.println(s1.size());
		
		
		
		
	}

}
