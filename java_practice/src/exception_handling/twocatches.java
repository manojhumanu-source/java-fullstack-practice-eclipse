package exception_handling;

 class twocatches {
public static void main(String[] args) {
	try {
		int x=1/0;
	}
	catch(ArrayIndexOutOfBoundsException a) {
		System.out.println("handled");
	}
	catch(ArithmeticException e1) {
		System.out.println("caught");
	}
}
}
