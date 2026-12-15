package comparable_ops;

// Comparator

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class St1{
	String n;
	int id;
	public St1(String n, int id) {
		this.n = n;
		this.id = id;
	}
	@Override
	public String toString() {
		return id+" "+n;
	}
}
class SortById implements Comparator<St1>{

	@Override
	public int compare(St1 o1, St1 o2) {
		return o1.id-o2.id;
	}
	
}
class SortByName implements Comparator<St1>{

	@Override
	public int compare(St1 o1, St1 o2) {
		return o1.n.compareTo(o2.n);
	}
	
}
public class Sam23 {
public static void main(String[] args) {
	ArrayList<St1> l=new  ArrayList<>();
	l.add(new St1("Alex", 5));
	l.add(new St1("Bob", 1));
	l.add(new St1("Chidu", 4));
	l.add(new St1("Dinuu", 3));
	l.add(new St1("karthi", 2));
//	System.out.println(l);
	Collections.sort(l,new SortByName());
	for(St1 x:l) {
		System.out.println(x.id+" "+x.n);
	}
}
}