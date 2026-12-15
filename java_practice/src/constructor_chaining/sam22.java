package constructor_chaining;
//within the classssssss
public class sam22 {

	public sam22() {
		this("this is second");
		System.out.println("this is first");
	}
	public sam22(String a) {
		this("this", " second");
		System.out.println(a);
	}
	
	public sam22(String a,String b) {
		System.out.println(a+ " "+b);
	}
	
	public static void main(String[] args) {
		sam22 n= new sam22();
	}

}
