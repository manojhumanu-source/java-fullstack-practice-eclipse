package wrapperclass;

import java.util.ArrayList;

public class home {
int cost;
String name;
String color;
public home(int cost, String name, String color) {
	super();
	this.cost = cost;
	this.name = name;
	this.color = color;
}
@Override
public String toString() {
	return "home [cost=" + cost + ", name=" + name + ", color=" + color + "]";
}
public static void main(String[] args) {
	ArrayList<home> l1= new ArrayList<home>();
	l1.add(new home(200000,"abc","red"));
	l1.add(new home(700000,"abc","grenn"));
	l1.add(new home(6700000,"abc","black"));
	for(int i=0;i<l1.size();i++)
		System.out.println(l1.get(i));
}
}
