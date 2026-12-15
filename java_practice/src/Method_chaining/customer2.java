package Method_chaining;

class RameshwaramCafe
{
	void food() {
		System.out.println("masala dosa");
	}
}
class DelivryBoy{
	RameshwaramCafe Delivery() {
		RameshwaramCafe r1=new RameshwaramCafe();
		return r1;
	}
}

class zomato{
	DelivryBoy order() {
		DelivryBoy d1=new DelivryBoy();
		return d1;
	}
}


public class customer2 {
	public static void main(String[] args) {
		
	
	 new zomato().order().Delivery().food();
	}
}
