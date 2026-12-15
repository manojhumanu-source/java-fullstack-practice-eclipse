package constructor_chaining;



 class demo{
	public demo() {
		System.out.println("this is demo");
	}
}
public class sam12 extends demo{
public sam12() {
	this("this is second");
	System.out.println("first");
}
public sam12(String a) {
	this("this is","first");
	System.out.println(a);
	
}
public sam12(String a, String b) {
	super();
	System.out.println(a+b);
}
public static void main(String[] args) {
	sam12 n=new sam12();
}
}
