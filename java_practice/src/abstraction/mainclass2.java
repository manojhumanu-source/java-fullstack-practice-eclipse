package abstraction;



interface Amazon{
	void Buy() ;
}
class Shoes implements Amazon{
	public void Buy() {
		System.out.println("Buy Shoes");
	}
}
class Dress implements Amazon{
	public void Buy() {
		System.out.println("Buy Dress");
	}
}
class Mobile implements Amazon{
	public void Buy() {
		System.out.println("Buy mobiles");
	}
}
class Stimulatorr{
	static void purchase(Amazon a) {
		a.Buy();
	}
}


public class mainclass2 {
	public static void main(String[] args) {
		Shoes s=new Shoes();
		Dress d=new Dress();
		Mobile m=new Mobile();
		Stimulatorr.purchase(s);
		Stimulatorr.purchase(d);
		Stimulatorr.purchase(m);
		
	}
}