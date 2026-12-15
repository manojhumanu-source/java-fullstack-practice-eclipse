package collection_prctc;

public class pizza {
String name;
int qty;
String size;

public pizza(String name) {
	this(name,1);
}
public pizza(String name,int qty) {
	this(name,qty,"small");
}
public pizza(String name,int qty,String size) {
	this.name=name;
	this.qty=qty;
	this.size=size;
}
public static void main(String[] args) {
	pizza p1=new pizza("paneer");
	System.out.println(p1.name+" "+p1.qty+" "+p1.size);
	pizza p2= new pizza("paneer",2);
	System.out.println(p2.name+" "+p2.qty+" "+p2.size);
}
}
