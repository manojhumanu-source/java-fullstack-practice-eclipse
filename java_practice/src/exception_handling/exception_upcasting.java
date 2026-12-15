package exception_handling;

public class exception_upcasting {
	public static void main(String[] args) {
		try {
			int i=1/0;
		}
		catch(ArithmeticException e1) {
			System.out.println("arithmetic handled");
		}
		catch(Exception e) {
			System.out.println("handled");
		}
	
	}

}
