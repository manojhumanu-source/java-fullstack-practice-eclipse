package exception_handling;

public class nullpointer {
public static void main(String[] args) {
	try {
		nullpointer e1=null;
		System.out.println(e1.hashCode());
	}
	catch(NullPointerException e) {
		System.out.println("handled");
	}
}
}
