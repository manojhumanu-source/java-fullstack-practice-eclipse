package exception_handling;

public class integerparseint {
public static void main(String[] args) {
	try {
		int a=Integer.parseInt("asd123");
		System.out.println(a);
	}
	catch(NumberFormatException e) {
		System.out.println("handled");
	}
}
}
