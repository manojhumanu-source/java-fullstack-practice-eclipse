package wrapperclass;

import java.util.ArrayList;

public class bike {
	int cost;
	String color;
	String brand;
	public bike(int cost, String color, String brand) {
		
		this.cost = cost;
		this.color = color;
		this.brand = brand;
	}
	
	public String toString() {
		return "bike [cost=" + cost + ", color=" + color + ", brand=" + brand + "]";
	}
	public static void main(String[] args) {
		ArrayList<bike> l1=new ArrayList<bike>();
		l1.add(new bike(10000,"red","tvs"));
		l1.add(new bike(10200,"blue","bajaj"));
		l1.add(new bike(134000,"red","hero"));
		l1.add(new bike(20000,"black","honda"));
		for(int i=0;i<l1.size();i++)
			System.out.println(l1.get(i));
	}

}
