package constructor_chaining;

class meesho {
	meesho() {
        System.out.println("Online Shopping");
    }
}

class Order extends meesho {
    String brand;
    String payment;

    Order() {
        this("H&M");
        System.out.println("Order placed");
    }

    Order(String brand) {
        this(brand, "UPI");
        System.out.println("Brand selected");
    }

    Order(String brand, String payment) {
        super();
        this.brand = brand;
        this.payment = payment;
    }

    public static void main(String[] args) {
        Order o = new Order();
        System.out.println(o.brand + " " + o.payment);

       System.out.println("--------");

        Order o1 = new Order("POCO_Mobile");
        System.out.println(o1.brand + " " + o1.payment);
        System.out.println("---------");
        Order o2=new Order("SAM_fridge","COD");
        System.out.println(o2.brand+" "+o2.payment);
        
    }
}