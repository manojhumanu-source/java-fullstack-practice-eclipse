package Method_chaining;
class swathi_hotel{
	void food() {
		System.out.println("uppppiiitttu");
	}
}

class DeliveryBoy{
	swathi_hotel delivery() {
		swathi_hotel s1= new swathi_hotel();
		return s1;
	}
}
class swiggy{
	DeliveryBoy order() {
		DeliveryBoy d1= new DeliveryBoy();
		return d1;
	}
}
public class custumer1 {
public static void main(String[] args) {
	swathi_hotel s1= new swiggy().order().delivery();
	s1.food();
}
}
