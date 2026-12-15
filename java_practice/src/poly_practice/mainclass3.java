package poly_practice;



class Mobiless{
	void features() {
		System.out.println("mobile features");
	}
}
class Vivo extends Mobiless{
	void features() {
		System.out.println("vivo");
	}
}
class Oppo extends Mobiless{
	void features() {
		System.out.println("oppo");
	}
}
class Redmi extends Mobiless{
	void features() {
		System.out.println("redmi");
	}
}
class Stimulatoor{
	static void Buy(Mobiless m) {
		m.features();
	}
}


public class mainclass3 {
	public static void main(String[] args) {
		Vivo v=new Vivo();
		Oppo o=new Oppo();
		Redmi r=new Redmi();
		Stimulatoor.Buy(v);
		Stimulatoor.Buy(o);
		Stimulatoor.Buy(r);
		
	}
}