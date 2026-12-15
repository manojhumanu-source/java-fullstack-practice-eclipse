package copy_constructor;

// Deep Copy

class Add1{
	String ad;
	public Add1(String ad) {
		this.ad=ad;
	}
}
public class Sam24 {
	String n;
	int id ;
	Add1 a1;
//Constructor
public Sam24(String n, int id,Add1 a1) {
		this.n = n;
		this.id = id;
		this.a1=a1;
	}
//Copy Constructor
public Sam24(Sam24 s1) {
	this.n=s1.n;
	this.id=s1.id;
	this.a1=new Add1(s1.a1.ad);
}
@Override
public String toString() {
	return n+" "+id+" "+a1.ad;
}
public static void main(String[] args) {
	Add1 a = new Add1("London");
	Sam24 n = new Sam24("bob",12,a);
	System.out.println(n);
	Sam24 n1 =new Sam24(n);
	System.out.println(n1);	
	System.out.println("---------");
	n1.a1.ad="Bengaluru";
	System.out.println(n);
	System.out.println(n1);	
}
}