package type_casting;
class demo{
	static int x=100;
}
class cool {
	 void print() {
		System.out.println("hi");
	}
	public static void main(String[] args) {
		System.out.println("hello");
	    cool c1 = new cool();
	    c1.print();
	    System.out.println(demo.x);
	}

}
