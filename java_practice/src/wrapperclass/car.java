package wrapperclass;

import java.util.ArrayList;

public class car {
	
		int cost;
		String color;
		String brand;
		public car(int cost, String color, String brand) {
			super();
			this.cost = cost;
			this.color = color;
			this.brand = brand;
		}
		
		public String toString() {
			return "car [cost=" + cost + ", color=" + color + ", brand=" + brand + "]";
		}
		public static void main(String[] args) {
			ArrayList<car> l1=new ArrayList<car>();
			l1.add(new car(100000,"red","lexus"));
			l1.add(new car(102000,"blue","maruti"));
			l1.add(new car(134000,"red","hero"));
			l1.add(new car(200000,"black","audi"));
			for(int i=0;i<l1.size();i++)
				System.out.println(l1.get(i));
		}

	}


