package wrapperclass;

import java.util.ArrayList;

public class cloth {
int cost;
String size;
String color;
public cloth(int cost, String size, String color) {
	super();
	this.cost = cost;
	this.size = size;
	this.color = color;
}
@Override
public String toString() {
	return "cloth [cost=" + cost + ", size=" + size + ", color=" + color + "]";
}
public static void main(String[] args) {
	ArrayList<cloth> l1= new ArrayList<cloth>();
	l1.add(new cloth(2000,"xl","red"));
	l1.add(new cloth(1000,"xxl","dye"));
	l1.add(new cloth(1500,"l","red"));
	l1.add(new cloth(1200,"l","green"));
	for(int i=0;i<l1.size();i++)
System.out.println(l1.get(i));
}
}
