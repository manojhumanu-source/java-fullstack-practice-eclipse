package wrapperclass;

import java.util.ArrayList;

public class course {
int cost;
String Uni_name;
String Course_Name;
@Override
public String toString() {
	return "course [cost=" + cost + ", Uni_name=" + Uni_name + ", Course_Name=" + Course_Name + "]";
}
public course(int cost, String uni_name, String course_Name) {
	super();
	this.cost = cost;
	Uni_name = uni_name;
	Course_Name = course_Name;
}
public static void main(String[] args) {
	ArrayList<course> l1=new ArrayList<course>();
	l1.add(new course(20000,"kuvempu","bca"));
	l1.add(new course(10000,"rajiv","bcom"));
	l1.add(new course(20300,"dfr","bsc"));
	l1.add(new course(30000,"abc","bca"));
	for(int i=0;i<l1.size();i++)
		System.out.println(l1.get(i));
	
	
}
}
