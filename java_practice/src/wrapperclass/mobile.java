package wrapperclass;

import java.util.ArrayList;

public class mobile {
int cost;
String model_name;
String color;
public mobile(int cost, String model_name, String color) {
	super();
	this.cost = cost;
	this.model_name = model_name;
	this.color = color;
}
@Override
public String toString() {
	return "mobile [cost=" + cost + ", model_name=" + model_name + ", color=" + color + "]";
}
public static void main(String[] args) {
	
ArrayList<mobile> l1=new ArrayList<mobile>();
l1.add(new mobile(20000,"lg","red"));
l1.add(new mobile(12000,"apple","black"));
l1.add(new mobile(21000,"samsung","green"));
for(int i=0;i<l1.size();i++)
	System.out.println(l1.get(i));
}
}
