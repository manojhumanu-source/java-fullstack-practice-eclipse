package priotityqueene;
import java.util.PriorityQueue;
public class pq {
	public static void main(String[] args) {
		PriorityQueue l1=new PriorityQueue();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(50);
		l1.add(-100);
		l1.add(90);
		l1.add(900);
//		l1.add(null);
		System.out.println(l1);
		l1.remove(10);
		System.out.println(l1);
		System.out.println(l1.size());
		System.out.println(l1.isEmpty());
		System.out.println(l1.contains(900));
		System.out.println();
		PriorityQueue l2=new PriorityQueue();
		l2.add(110);
		l2.add(210);
		l2.add(300);
		l2.add(520);
		System.out.println(l2);
		l1.addAll(l2);
		System.out.println(l1);
		l1.removeAll(l2);
		System.out.println(l1);
		l1.retainAll(l2);
		System.out.println(l1);
		System.out.println();
	}

}
