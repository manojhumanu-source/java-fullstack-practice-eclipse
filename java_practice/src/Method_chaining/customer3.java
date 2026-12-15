package Method_chaining;
class clothfactory{
	void cloths() {
		System.out.println("shirts");
	}
}

class deliveryboy{
	clothfactory delivery() {
		clothfactory c1= new clothfactory();
		return c1;
	}
}
class meesho{
	deliveryboy order() {
		deliveryboy d1= new deliveryboy();
		return d1;
	}
	
}



public class customer3 {
	public static void main(String[] args) {
		 new meesho().order().delivery().cloths();
	}

}
