package Method_chaining;
class teslawarehouse{
	void car() {
		System.out.println("tesla model s");
	}
}
class teslaShowroom{
	teslawarehouse order() {
		teslawarehouse t1= new teslawarehouse();
		return t1;
	}
}
public class customer4 {
	public static void main(String[] args) {
		 new teslaShowroom().order().car();
	}

}
