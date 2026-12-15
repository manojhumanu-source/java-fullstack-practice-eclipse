package comparable_ops;

import java.util.Collections;
import java.util.Vector;

public class Employee implements Comparable<Employee> {
	String name;
	int id;
	public Employee(String name, int id) {
		
		this.name = name;
		this.id = id;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + "]";
	}
	@Override
	public int compareTo(Employee o1) {
		// TODO Auto-generated method stub
		return this.id-o1.id;
	}
	public static void main(String[] args) {
		Vector<Employee> l= new Vector();
		l.add(new Employee("abc", 2));
		l.add(new Employee("def", 22));
		l.add(new Employee("ghi", 12));
		l.add(new Employee("jkl", 121));
		Collections.sort(l);
		for(Employee x:l) {
			System.out.println();
		}
	}

}
