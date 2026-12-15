package Method_chaining;
class adidaswarehouse{
	void cloths() {
		System.out.println("adidas pant");
	}
}
class deliveryboy1{
	adidaswarehouse delivery() {
	adidaswarehouse a1= new adidaswarehouse();
	return a1;
	}
}
class flipkart{
	deliveryboy1 order() {
		deliveryboy1 d1= new deliveryboy1();
		return d1;
	}
}
public class customer5 {
public static void main(String[] args) {
	 new flipkart().order().delivery().cloths();
}
}
