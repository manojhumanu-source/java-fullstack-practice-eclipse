package poly_practice;



class Train{
	void travel() {
		System.out.println("travelling");
	}
}
class Firstclass extends Train{
	void travel() {
		System.out.println("first class");
	}
}
class Sleeper extends Train{
	void travel() {
		System.out.println("sleeper");
	}
}
class Secondclass extends Train{
	void travel() {
		System.out.println("second class");
	}
}
class Simulator{
	static void using(Train t) {
		t.travel();
	}
}


public class mainclass4 {
	public static void main(String[] args) {
		Firstclass f=new Firstclass();
		Sleeper s=new Sleeper();
		Secondclass se=new Secondclass();
		Simulator.using(f);
		Simulator.using(s);
		Simulator.using(se);
		
	}
}
