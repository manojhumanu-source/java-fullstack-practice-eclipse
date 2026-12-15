package exception_handling;

public class stack_unwinding {
	static void  disp1() {
		int i=1/0;
		System.out.println(i);
	}
	static void disp2() {
		disp1();
	}
	static void disp3() {
		disp2();
	}
	public static void main(String[] args) {
		try {
		disp3();
		}
		catch(ArithmeticException e){
			System.out.println("handled");
			e.printStackTrace();
		}
		
	}

}
