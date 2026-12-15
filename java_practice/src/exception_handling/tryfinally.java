package exception_handling;

public class tryfinally {
	public static void main(String[] args) {
		try {
			int i=1/0;
		}
		finally {
			System.out.println("finally block");
		}
	}

}
