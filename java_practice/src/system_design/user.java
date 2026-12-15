package system_design;

import java.util.ArrayList;

class shoppingCart{
	private static shoppingCart cart;
	ArrayList<String> list = new ArrayList<String>();
	private shoppingCart() {
		System.out.println("product details");
	}
	public void addProduct(String product) {
		list.add(product);
	}
	public void displaycart() {
		for(String x:list) {
			System.out.println(x);
		}
	}
	public static shoppingCart getInstance() {
		if(cart==null) {
			cart =new shoppingCart();
		}
		return cart;
	}
}
public class user {
	public static void main(String[] args) {
		shoppingCart shop;
		shop=shoppingCart.getInstance();
		shop.addProduct("shoes");
		shop=shoppingCart.getInstance();
		shop.addProduct("sunglasses");
		shop=shoppingCart.getInstance();
		shop.addProduct("sockssss");
		
		
		shop.displaycart();
	}

}
