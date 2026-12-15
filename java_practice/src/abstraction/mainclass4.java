package abstraction;

interface Train{
	void travel() ;
}
class Firstclass implements Train{
	public void travel() {
		System.out.println("first class");
	}
}
class Sleeper implements Train{
  public void travel() {
		System.out.println("sleeper");
	}
}
class Secondclass implements Train{
	public void travel() {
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

