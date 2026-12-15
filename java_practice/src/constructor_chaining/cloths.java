package constructor_chaining;

public class cloths {
	
	String type;
	String color;
	String size;
	double price;

	public cloths(String type) {
		this(type,"yellow");
	}
	public cloths(String type,String color) {
		this(type,color,"xl");
	}
	public cloths(String type,String color,String size) {
		this(type,color,size,2000);
	}


	public cloths(String type, String color, String size, double price) {
		this.type = type;
		this.color = color;
		this.size = size;
		this.price = price;
	}
	public static void main(String[] args) {
		cloths d1=new cloths("half t-Shirt");
		System.out.println(d1.type+" "+d1.color+" "+d1.size+" "+d1.price);
		cloths d2=new cloths("tshirt","gray","l",399.99);
		System.out.println(d2.type+" "+d2.color+" "+d2.size+" "+d2.price);
	}
	}

