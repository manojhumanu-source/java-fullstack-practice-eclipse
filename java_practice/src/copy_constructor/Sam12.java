package copy_constructor;
//shallow copy

class Add{
	String ad;
	public Add(String ad) {
		this.ad=ad;
	}
}
public class Sam12 {
	String n;
	int id ;
	Add a1;
//Constructor
public Sam12(String n, int id,Add a1) {
		this.n = n;
		this.id = id;
		this.a1=a1;
	}
//Copy Constructor
public Sam12(Sam12 s1) {
	this.n=s1.n;
	this.id=s1.id;
	this.a1=s1.a1;
}
@Override
public String toString() {
	return n+" "+id+" "+a1.ad;
}
public static void main(String[] args) {
	Add a = new Add("London");
	Sam12 n = new Sam12("bob",12,a);
	System.out.println(n);
	Sam12 n1 =new Sam12(n);
	System.out.println(n1);	
	System.out.println("---------");
	n1.a1.ad="Bengaluru";
	System.out.println(n);
	System.out.println(n1);	
}
}