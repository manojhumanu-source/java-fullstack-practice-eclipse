package poly_practice;


class LG{
	void select() {
		System.out.println("purchase items");
	}
}
class Mobiles extends LG{
	void select() {
		System.out.println("purchase mobiles");
	}
}
class Refrigirators extends LG{
	void select() {
		System.out.println("purchase Refrigirator");
	}
}
class Television extends LG{
	void select() {
		System.out.println("purchase Television");
	}
}
class Stimulator{
	static void Buy(LG l) {
		l.select();
	}
}


public class mainclass1 {
	public static void main(String[] args) {
		Mobiles m=new Mobiles();
		Refrigirators r=new Refrigirators();
		Television t=new Television();
		Stimulator.Buy(m);
		Stimulator.Buy(r);
		Stimulator.Buy(t);
		
	}
}